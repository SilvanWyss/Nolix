/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.itemmenu;

import java.util.function.Consumer;

import ch.nolix.base.foundation.util.IdCreator;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;
import ch.nolix.system.element.mutableelement.AbstractMutableElementWithProperties;
import ch.nolix.system.element.valueproperty.OptionalValueProperty;
import ch.nolix.system.element.valueproperty.ValueProperty;
import ch.nolix.systemapi.control.itemmenu.IItemMenuItem;

/**
 * @author Silvan Wyss
 */
public final class ItemMenuItem extends AbstractMutableElementWithProperties implements IItemMenuItem<ItemMenuItem> {
  public static final boolean DEFAULT_SELECTION_FLAG = false;

  private static final String ID_HEADER = PascalCaseVariableNameCatalog.ID;

  private static final String TEXT_HEADER = PascalCaseVariableNameCatalog.TEXT;

  private static final String SELECTION_FLAG_HEADER = "Selected";

  private AbstractItemMenu<?, ?> optionalParentMenu;

  private final OptionalValueProperty<String> id = //
  OptionalValueProperty.forStringWithNameAndSetter(ID_HEADER, this::setId);

  private final ValueProperty<String> text = //
  ValueProperty.forStringWithNameAndDefaultValueAndSetter(TEXT_HEADER, StringCatalog.EMPTY_STRING, this::setText);

  private final ValueProperty<Boolean> selectionFlag = //
  ValueProperty.forBooleanWithNameAndDefaultValueAndSetter(
    SELECTION_FLAG_HEADER,
    DEFAULT_SELECTION_FLAG,
    this::setSelectionFlag);

  private final Consumer<IItemMenuItem<?>> optionalSelectAction;

  /**
   * Creates a new {@link ItemMenuItem}.
   */
  private ItemMenuItem() {
    optionalSelectAction = null;
  }

  /**
   * Creates a new {@link ItemMenuItem} with the given selectAction.
   * 
   * @param selectAction
   */
  private ItemMenuItem(final Consumer<IItemMenuItem<?>> selectAction) {
    Validator.assertThat(selectAction).thatIsNamed("select action").isNotNull();

    this.optionalSelectAction = selectAction;
  }

  /**
   * @return a new blank {@link ItemMenuItem}
   */
  public static ItemMenuItem createBlankItem() {
    return withText(StringCatalog.EMPTY_STRING);
  }

  /**
   * @param specification
   * @return a new {@link ItemMenuItem} from the given specification
   * @throws RuntimeException if the given specification does not represent a
   *                          {@link ItemMenuItem}
   */
  public static ItemMenuItem fromSpecification(final Node<?> specification) {
    final var item = new ItemMenuItem();
    item.resetFromSpecification(specification);

    return item;
  }

  /**
   * @param id
   * @param text
   * @return a new {@link ItemMenuItem} with the given id and text
   */
  public static ItemMenuItem withIdAndText(
    final String id,
    final String text) {
    final var item = new ItemMenuItem();
    item.setId(id);
    item.setText(text);

    return item;
  }

  /**
   * @param id
   * @param text
   * @param selectAction
   * @return a new {@link ItemMenuItem} with the given id, text and selectAction
   */
  public static ItemMenuItem withIdAndTextAndSelectAction(
    final String id,
    final String text,
    final Runnable selectAction) {
    @SuppressWarnings("unused")
    final var item = new ItemMenuItem(i -> selectAction.run());

    item.setId(id);
    item.setText(text);

    return item;
  }

  /**
   * @param id
   * @param text
   * @param selectAction
   * @return a new {@link ItemMenuItem} with the given id, text and selectAction
   */
  public static ItemMenuItem withIdAndTextAndSelectAction(
    final String id,
    final String text,
    final Consumer<IItemMenuItem<?>> selectAction) {
    final var item = new ItemMenuItem(selectAction);
    item.setId(id);
    item.setText(text);

    return item;
  }

  /**
   * @param text
   * @return a new {@link ItemMenuItem} with the given text
   */
  public static ItemMenuItem withText(
    final String text) {
    final var item = new ItemMenuItem();
    item.setId(IdCreator.createIdOf10HexadecimalCharacters());
    item.setText(text);

    return item;
  }

  /**
   * @param text
   * @param selectAction
   * @return a new {@link ItemMenuItem} with the given text and selectAction
   */
  public static ItemMenuItem withTextAndSelectAction(
    final String text,
    final Runnable selectAction) {
    @SuppressWarnings("unused")
    final var item = new ItemMenuItem(i -> selectAction.run());

    item.setId(IdCreator.createIdOf10HexadecimalCharacters());
    item.setText(text);

    return item;
  }

  /**
   * @param text
   * @param selectAction
   * @return a new {@link ItemMenuItem} with the given text and selectAction
   */
  public static ItemMenuItem withTextAndSelectAction(
    final String text,
    final Consumer<IItemMenuItem<?>> selectAction) {
    final var item = new ItemMenuItem(selectAction);
    item.setId(IdCreator.createIdOf10HexadecimalCharacters());
    item.setText(text);

    return item;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToMenu() {
    return optionalParentMenu != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getId() {
    return id.getStoredValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getText() {
    return text.getStoredValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isBlank() {
    return getText().isEmpty();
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
    unselect();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void select() {
    if (!isSelected()) {
      selectWhenNotSelected();
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void unselect() {
    selectionFlag.setValue(false);
  }

  /**
   * Sets the given parentMenu to the current {@link ItemMenuItem}.
   * 
   * @param parentMenu
   */
  void setParentMenu(final AbstractItemMenu<?, ?> parentMenu) {
    Validator.assertThat(parentMenu).thatIsNamed("parent menu").isNotNull();

    this.optionalParentMenu = parentMenu;
  }

  /**
   * @return true if the current {@link ItemMenuItem} has a select action, false
   *         otherwise
   */
  private boolean hasSelectAction() {
    return optionalSelectAction != null;
  }

  /**
   * Runs the select action of the current {@link ItemMenuItem} if it has one.
   */
  private void runOptionalSelectAction() {
    if (hasSelectAction()) {
      optionalSelectAction.accept(this);
    }
  }

  /**
   * Selects the current {@link ItemMenuItem} for the case that it is not
   * selected. Unselects the other items of the parent menu of the current
   * {@link ItemMenuItem}.
   */
  private void selectWhenNotSelected() {
    unselectItemsOfOptionalParentMenu();

    selectionFlag.setValue(true);

    if (belongsToMenu()) {
      optionalParentMenu.runOptionalSelectActionForItem(this);
    }

    runOptionalSelectAction();
  }

  /**
   * Sets the given id to the current {@link ItemMenuItem}.
   * 
   * @param id
   * @throws RuntimeException if the given id is null or blank
   */
  private void setId(final String id) {
    Validator.assertThat(id).thatIsNamed(LowerCaseVariableNameCatalog.ID).isNotBlank();

    this.id.setValue(id);
  }

  /**
   * Selects the current {@link ItemMenuItem} if the given selected is true,
   * unselects it otherwise.
   * 
   * @param selected
   */
  private void setSelectionFlag(final boolean selected) {
    if (selected) {
      select();
    } else {
      unselect();
    }
  }

  /**
   * Sets the given text to the current {@link ItemMenuItem}.
   * 
   * @param text
   */
  private void setText(final String text) {
    this.text.setValue(text);
  }

  /**
   * Unselects the items of the parent menu of the current {@link ItemMenuItem}
   * if it belongs to a menu.
   */
  private void unselectItemsOfOptionalParentMenu() {
    if (belongsToMenu()) {
      optionalParentMenu.getStoredItems().forEach(IItemMenuItem::unselect);
    }
  }
}
