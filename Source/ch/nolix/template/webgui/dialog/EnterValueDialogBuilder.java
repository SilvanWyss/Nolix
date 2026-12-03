/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.template.webgui.dialog;

import java.util.function.Consumer;

import ch.nolix.base.foundation.util.FunctionService;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.baseapi.programcontrol.builder.Builder;
import ch.nolix.system.control.button.Button;
import ch.nolix.system.control.horizontalstack.HorizontalStack;
import ch.nolix.system.control.label.Label;
import ch.nolix.system.control.textbox.Textbox;
import ch.nolix.system.control.validationlabel.ValidationLabel;
import ch.nolix.system.control.verticalstack.VerticalStack;
import ch.nolix.system.webgui.main.Layer;
import ch.nolix.systemapi.control.button.ButtonRole;
import ch.nolix.systemapi.control.container.ContainerRole;
import ch.nolix.systemapi.webgui.main.ILayer;
import ch.nolix.systemapi.webgui.main.LayerRole;
import ch.nolix.template.webgui.textcatalog.SentenceCatalog;

/**
 * @author Silvan Wyss
 */
public final class EnterValueDialogBuilder implements Builder<ILayer> {
  private static final String DEFAULT_INFO_TEXT = SentenceCatalog.ENTER_VALUE;

  private static final String DEFAULT_ORIGINAL_VALUE = StringCatalog.EMPTY_STRING;

  private static final String DEFAULT_CONFIRM_BUTTON_TEXT = StringCatalog.FAT_CHECK_MARK;

  private static final String DEFAULT_CANCEL_BUTTON_TEXT = StringCatalog.LONG_LEFT_ARROW;

  private static final Consumer<String> DEFAULT_VALUE_TAKER = FunctionService::takeObjectAndDoNothing;

  private String infoText = DEFAULT_INFO_TEXT;

  private String originalValue = DEFAULT_ORIGINAL_VALUE;

  private String cancelButtonText = DEFAULT_CANCEL_BUTTON_TEXT;

  private String confirmButtonText = DEFAULT_CONFIRM_BUTTON_TEXT;

  private Consumer<String> valueTaker = DEFAULT_VALUE_TAKER;

  /**
   * {@inheritDoc}
   */
  @Override
  public ILayer build() {
    final var valueTextbox = new Textbox().setText(originalValue);

    return //
    new Layer()
      .setRole(LayerRole.DIALOG_LAYER)
      .setRootControl(
        new VerticalStack()
          .setRole(ContainerRole.DIALOG_CONTAINER)
          .addControls(
            new Label()
              .setText(getInfoText()),
            new ValidationLabel(),
            valueTextbox,
            new HorizontalStack()
              .addControls(
                new Button()
                  .setRole(ButtonRole.CANCEL_BUTTON)
                  .setText(getCancelButtonText())
                  .setLeftMouseButtonPressAction(b -> b.getStoredParentLayer().removeSelfFromGui()),
                new Button()
                  .setRole(ButtonRole.CONFIRM_BUTTON)
                  .setText(getConfirmButtonText())
                  .setLeftMouseButtonPressAction(
                    () -> EnterValueDialogBuilderHelper.confirmNewValue(valueTextbox, valueTaker)))));
  }

  /**
   * Sets the given cancelButtonText to the current
   * {@link EnterValueDialogBuilder}.
   * 
   * @param cancelButtonText
   * @return the current {@link EnterValueDialogBuilder}
   */
  public EnterValueDialogBuilder setCancelButtonText(final String cancelButtonText) {
    Validator.assertThat(cancelButtonText).thatIsNamed("cancel button text").isNotBlank();

    this.cancelButtonText = cancelButtonText;

    return this;
  }

  /**
   * Sets the given confirmButtonText to the current
   * {@link EnterValueDialogBuilder}.
   * 
   * @param confirmButtonText
   * @return the current {@link EnterValueDialogBuilder}
   */
  public EnterValueDialogBuilder setConfirmButtonText(final String confirmButtonText) {
    Validator.assertThat(confirmButtonText).thatIsNamed("confirm button text").isNotBlank();

    this.confirmButtonText = confirmButtonText;

    return this;
  }

  /**
   * Sets the given infoText to the current {@link EnterValueDialogBuilder}.
   * 
   * @param infoText
   * @return the current {@link EnterValueDialogBuilder}
   */
  public EnterValueDialogBuilder setInfoText(final String infoText) {
    Validator.assertThat(infoText).thatIsNamed("info text").isNotBlank();

    this.infoText = infoText;

    return this;
  }

  /**
   * Sets the given originalValue to the current {@link EnterValueDialogBuilder}.
   * 
   * @param originalValue
   * @return the current {@link EnterValueDialogBuilder}
   */
  public EnterValueDialogBuilder setOriginalValue(final String originalValue) {
    Validator.assertThat(originalValue).thatIsNamed("original value").isNotNull();

    this.originalValue = originalValue;

    return this;
  }

  /**
   * Sets the given valueTaker to the current {@link EnterValueDialogBuilder}.
   * 
   * @param valueTaker
   * @return the current {@link EnterValueDialogBuilder}
   */
  public EnterValueDialogBuilder setValueTaker(final Consumer<String> valueTaker) {
    Validator.assertThat(valueTaker).thatIsNamed("value taker").isNotNull();

    this.valueTaker = valueTaker;

    return this;
  }

  /**
   * @return the cancel button text of the current
   *         {@link EnterValueDialogBuilder}
   */
  private String getCancelButtonText() {
    return cancelButtonText;
  }

  /**
   * @return the confirm button text of the current
   *         {@link EnterValueDialogBuilder}
   */
  private String getConfirmButtonText() {
    return confirmButtonText;
  }

  /**
   * @return the info text of the current {@link EnterValueDialogBuilder}
   */
  private String getInfoText() {
    return infoText;
  }
}
