/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.template.webgui.dialog;

import java.util.function.Consumer;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.programcontrol.builder.Builder;
import ch.nolix.system.control.button.Button;
import ch.nolix.system.control.horizontalstack.HorizontalStack;
import ch.nolix.system.control.label.Label;
import ch.nolix.system.control.verticalstack.VerticalStack;
import ch.nolix.system.webgui.main.Layer;
import ch.nolix.systemapi.control.button.ButtonRole;
import ch.nolix.systemapi.control.button.IButton;
import ch.nolix.systemapi.control.container.ContainerRole;
import ch.nolix.systemapi.webgui.main.ILayer;
import ch.nolix.systemapi.webgui.main.LayerRole;

/**
 * @author Silvan Wyss
 */
public final class ShowValueDialogBuilder implements Builder<ILayer> {
  private static final String DEFAULT_VALUE_NAME = LowerCaseVariableNameCatalog.VALUE;

  private static final String DEFAULT_CONFIRM_BUTTON_TEXT = StringCatalog.LONG_LEFT_ARROW;

  private String valueName = DEFAULT_VALUE_NAME;

  private String value = StringCatalog.ZERO;

  private String confirmButtonText = DEFAULT_CONFIRM_BUTTON_TEXT;

  private Consumer<String> valueCopier;

  /**
   * {@inheritDoc}
   */
  @Override
  public ILayer build() {
    return new Layer()
      .setRole(LayerRole.DIALOG_LAYER)
      .setRootControl(
        new VerticalStack()
          .setRole(ContainerRole.DIALOG_CONTAINER)
          .addControls(
            new Label()
              .setText(getValueName() + ":"),
            new HorizontalStack()
              .addControls(
                new Label()
                  .setText(getValue()),
                new Button()
                  .setVisibility(hasValueCopier())
                  .setText("Copy")
                  .setLeftMouseButtonPressAction(
                    (IButton button) -> {
                      getValueCopier().accept(value);
                      button.getStoredParentLayer().removeSelfFromGui();
                    })),
            new Button()
              .setRole(ButtonRole.CONFIRM_BUTTON)
              .setText(getConfirmButtonText())
              .setLeftMouseButtonPressAction(b -> b.getStoredParentLayer().removeSelfFromGui())));
  }

  /**
   * Sets the given confirmButtonText to the current
   * {@link ShowValueDialogBuilder}.
   * 
   * @param confirmButtonText
   * @return the current {@link ShowValueDialogBuilder}
   */
  public ShowValueDialogBuilder setConfirmButtonText(final String confirmButtonText) {
    this.confirmButtonText = confirmButtonText;

    return this;
  }

  /**
   * Sets the given value to the current {@link ShowValueDialogBuilder}.
   * 
   * @param value
   * @return the current {@link ShowValueDialogBuilder}
   */
  public ShowValueDialogBuilder setValue(final String value) {
    this.value = value;

    return this;
  }

  /**
   * Sets the given valueCopier to the current {@link ShowValueDialogBuilder}.
   * 
   * @param valueCopier
   * @return the current {@link ShowValueDialogBuilder}
   */
  public ShowValueDialogBuilder setValueCopier(final Consumer<String> valueCopier) {
    this.valueCopier = valueCopier;

    return this;
  }

  /**
   * Sets the given valueName to the current {@link ShowValueDialogBuilder}.
   * 
   * @param valueName
   * @return the current {@link ShowValueDialogBuilder}
   */
  public ShowValueDialogBuilder setValueName(final String valueName) {
    this.valueName = valueName;

    return this;
  }

  /**
   * @throws RuntimeException if the current {@link ShowValueDialogBuilder} does
   *                          not have a value copier
   */
  private void assertHasValueCopier() {
    if (!hasValueCopier()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "value copier");
    }
  }

  /**
   * @return the confirm button text of the current
   *         {@link ShowValueDialogBuilder}
   */
  private String getConfirmButtonText() {
    return confirmButtonText;
  }

  /**
   * @return the value of the current {@link ShowValueDialogBuilder}
   */
  private String getValue() {
    return value;
  }

  /**
   * @return the value copier of the current {@link ShowValueDialogBuilder}
   * @throws RuntimeException if the current {@link ShowValueDialogBuilder} does
   *                          not have a value copier
   */
  private Consumer<String> getValueCopier() {
    assertHasValueCopier();

    return valueCopier;
  }

  /**
   * @return the value name of the current {@link ShowValueDialogBuilder}
   */
  private String getValueName() {
    return valueName;
  }

  /**
   * @return true if the current {@link ShowValueDialogBuilder} has a value
   *         copier, false otherwise
   */
  private boolean hasValueCopier() {
    return valueCopier != null;
  }
}
