/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.tabcontainer;

import java.util.Optional;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentBelongsToParentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotBelongToParentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;
import ch.nolix.system.element.mutableelement.AbstractMutableElementWithProperties;
import ch.nolix.system.element.valueproperty.OptionalValueProperty;
import ch.nolix.system.element.valueproperty.ValueProperty;
import ch.nolix.system.webgui.controltool.ControlTool;
import ch.nolix.system.webgui.main.ControlFactory;
import ch.nolix.system.webgui.main.ControlParent;
import ch.nolix.systemapi.control.tabcontainer.ITabContainer;
import ch.nolix.systemapi.control.tabcontainer.ITabContainerTab;
import ch.nolix.systemapi.webgui.main.Control;

/**
 * @author Silvan Wyss
 */
public final class TabContainerTab extends AbstractMutableElementWithProperties implements ITabContainerTab {
  public static final String DEFAULT_HEADER = PascalCaseVariableNameCatalog.HEADER;

  public static final boolean DEFAULT_SELECTION_FLAG = false;

  private static final String HEADER_HEADER = PascalCaseVariableNameCatalog.HEADER;

  private static final String SELECTION_FLAG_HEADER = "Selected";

  private static final String ROOT_CONTROL_HEADER = "RootControl";

  private static final ControlTool CONTROL_TOOL = new ControlTool();

  private ITabContainer optionalParentTabContainer;

  private final ValueProperty<String> header = //
  ValueProperty.forStringWithNameAndDefaultValueAndSetter(HEADER_HEADER, DEFAULT_HEADER, this::setHeader);

  private final ValueProperty<Boolean> selectionFlag = //
  ValueProperty.forBooleanWithNameAndDefaultValueAndSetter(
    SELECTION_FLAG_HEADER,
    DEFAULT_SELECTION_FLAG,
    this::setSelectionFlag);

  private final OptionalValueProperty<Control<?, ?>> memberRootControl = //
  OptionalValueProperty.withNameAndSetterAndValueMapperAndSpecificationMapper(
    ROOT_CONTROL_HEADER,
    this::setRootControl,
    ControlFactory::createControlFromSpecification,
    Control::getSpecification);

  /**
   * Creates a new {@link TabContainerTab}.
   */
  public TabContainerTab() {
    optionalParentTabContainer = null;
  }

  /**
   * @param specification
   * @return a new {@link TabContainerTab} from the given specification
   * @throws RuntimeException if the given specification does not represent a
   *                          {@link TabContainerTab}
   */
  public static TabContainerTab fromSpecification(final Node<?> specification) {
    final var tab = new TabContainerTab();
    tab.resetFromSpecification(specification);

    return tab;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToTabContainer() {
    return optionalParentTabContainer != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clear() {
    memberRootControl.clear();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getHeader() {
    return header.getStoredValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Optional<Control<?, ?>> getOptionalStoredControlByInternalId(final String internalId) {
    if (isEmpty()) {
      return Optional.empty();
    }

    final var rootControl = getStoredRootControl();

    if (rootControl.hasInternalId(internalId)) {
      return Optional.of(rootControl);
    }

    return rootControl.getOptionalStoredChildControlByInternalId(internalId);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<Control<?, ?>> getStoredControls() {
    if (isEmpty()) {
      return ImmutableList.createEmpty();
    }

    return CONTROL_TOOL.getListWithControlAndChildControlsRecursively(getStoredRootControl());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITabContainer getStoredParentTabContainer() {
    assertBelongsToTabContainer();

    return optionalParentTabContainer;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Control<?, ?> getStoredRootControl() {
    return memberRootControl.getStoredValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return memberRootControl.isEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isSelected() {
    return selectionFlag.getStoredValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void reset() {
    setHeader(DEFAULT_HEADER);
    unselect();
    clear();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void select() {
    if (!isSelected()) {
      selectWhenIsNotSelected();
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITabContainerTab setHeader(final String header) {
    Validator.assertThat(header).thatIsNamed(LowerCaseVariableNameCatalog.HEADER).isNotBlank();

    this.header.setValue(header);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITabContainerTab setRootControl(final Control<?, ?> rootControl) {
    if (belongsToTabContainer()) {
      final var controlParent = ControlParent.forControl(getStoredParentTabContainer());

      rootControl.setControlParent(controlParent);
    }

    memberRootControl.setValue(rootControl);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void unselect() {
    if (isSelected()) {
      unselectWhenIsSelected();
    }
  }

  /**
   * Sets the given tabContainer as parent {@link ITabContainer} to the current
   * {@link TabContainerTab}.
   * 
   * @param tabContainer
   */
  void setParentTabContainer(final ITabContainer tabContainer) {
    Validator.assertThat(tabContainer).thatIsNamed("tab container").isNotNull();

    assertDoesNotBelongToTabContainer();

    optionalParentTabContainer = tabContainer;
  }

  /**
   * @throws RuntimeException if the current {@link TabContainerTab} does not
   *                          belong to a {@link ITabContainer}
   */
  private void assertBelongsToTabContainer() {
    if (!belongsToTabContainer()) {
      throw ArgumentDoesNotBelongToParentException.forArgument(this);
    }
  }

  /**
   * @throws RuntimeException if the current {@link TabContainerTab} belongs to a
   *                          {@link ITabContainer}
   */
  private void assertDoesNotBelongToTabContainer() {
    if (belongsToTabContainer()) {
      throw ArgumentBelongsToParentException.forArgumentAndParent(this, getStoredParentTabContainer());
    }
  }

  /**
   * Selects the current {@link TabContainerTab} for the case that the current
   * {@link TabContainerTab} is not selected.
   */
  private void selectWhenIsNotSelected() {
    if (belongsToTabContainer()) {
      getStoredParentTabContainer().getStoredTabs().forEach(ITabContainerTab::unselect);
    }

    selectionFlag.setValue(true);
  }

  /**
   * Selects the current {@link TabContainerTab} if the given selectionFlag is
   * true, un-selects the current {@link TabContainerTab} otherwise.
   * 
   * @param selectionFlag
   */
  private void setSelectionFlag(final boolean selectionFlag) {
    if (selectionFlag) {
      select();
    } else {
      unselect();
    }
  }

  /**
   * Un-selects the current {@link TabContainerTab} for the case that the current
   * {@link TabContainerTab} is selected.
   */
  private void unselectWhenIsSelected() {
    selectionFlag.setValue(false);
  }
}
