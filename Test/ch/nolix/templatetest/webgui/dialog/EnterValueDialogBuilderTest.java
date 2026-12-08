/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.templatetest.webgui.dialog;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.util.function.Consumer;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.system.webgui.main.WebGui;
import ch.nolix.systemapi.control.button.ButtonRole;
import ch.nolix.systemapi.control.button.IButton;
import ch.nolix.systemapi.control.textbox.ITextbox;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.main.LayerRole;
import ch.nolix.template.webgui.dialog.EnterValueDialogBuilder;

/**
 * @author Silvan Wyss
 */
final class EnterValueDialogBuilderTest {
  @Test
  void testCase_build() {
    // setup
    final var testUnit = new EnterValueDialogBuilder();

    // execute
    final var result = testUnit.build();

    // verify
    assertThat(result.getRole()).is(LayerRole.DIALOG_LAYER);
    final var controls = result.getStoredControls();
    assertThat(controls).contains(this::isConfirmButton);
    assertThat(controls).contains(this::isCancelButton);
  }

  @Test
  @SuppressWarnings("unchecked")
  void testCase_build_thenAddToWebGui_thenClickCancelButton() {
    // define test parameters
    final var value = "777";

    // setup
    final var webGui = new WebGui();
    final var testUnit = new EnterValueDialogBuilder();
    final var valueTakerMock = Mockito.mock(Consumer.class);
    testUnit.setValueTaker(valueTakerMock);

    // execute part 1
    final var result = testUnit.build();
    webGui.pushLayer(result);

    // execute part 2
    final var valueTextbox = result.getStoredControls().getStoredFirstOfType(ITextbox.class);
    valueTextbox.setText(value);

    // execute part 3
    final var cancelButton = (IButton) result.getStoredControls().getStoredFirst(this::isCancelButton);
    cancelButton.pressLeftMouseButton();

    // verify
    assertThat(result.belongsToGui()).isFalse();
    Mockito.verify(valueTakerMock, Mockito.never()).accept(ArgumentMatchers.any());
  }

  @Test
  @SuppressWarnings("unchecked")
  void testCase_build_thenAddToWebGui_thenEnterValue_thenClickConfirmButton() {
    // define test parameters
    final var value = "777";

    // setup
    final var webGui = new WebGui();
    final var testUnit = new EnterValueDialogBuilder();
    final var valueTakerMock = Mockito.mock(Consumer.class);
    testUnit.setValueTaker(valueTakerMock);

    // execute part 1
    final var result = testUnit.build();
    webGui.pushLayer(result);

    // execute part 2
    final var valueTextbox = result.getStoredControls().getStoredFirstOfType(ITextbox.class);
    valueTextbox.setText(value);

    // execute part 3
    final var confirmButton = (IButton) result.getStoredControls().getStoredFirst(this::isConfirmButton);
    confirmButton.pressLeftMouseButton();

    // verify
    assertThat(result.belongsToGui()).isFalse();
    Mockito.verify(valueTakerMock).accept(value);
  }

  @Test
  @SuppressWarnings("unchecked")
  void testCase_build_thenClickCancelButton() {
    // setup
    final var testUnit = new EnterValueDialogBuilder();
    final var valueTakerMock = Mockito.mock(Consumer.class);
    testUnit.setValueTaker(valueTakerMock);

    // execute part 1
    final var result = testUnit.build();

    // execute part 2
    final var cancelButton = (IButton) result.getStoredControls().getStoredFirst(this::isCancelButton);
    cancelButton.pressLeftMouseButton();

    // verify
    Mockito.verify(valueTakerMock, Mockito.never()).accept(ArgumentMatchers.any());
  }

  @Test
  @SuppressWarnings("unchecked")
  void testCase_build_thenClickConfirmButton() {
    // setup
    final var testUnit = new EnterValueDialogBuilder();
    final var valueTakerMock = Mockito.mock(Consumer.class);
    testUnit.setValueTaker(valueTakerMock);

    // execute part 1
    final var result = testUnit.build();

    // execute part 2
    final var confirmButton = (IButton) result.getStoredControls().getStoredFirst(this::isConfirmButton);
    confirmButton.pressLeftMouseButton();

    // verify
    Mockito.verify(valueTakerMock).accept(StringCatalog.EMPTY_STRING);
  }

  private boolean isCancelButton(final Control<?, ?> control) {
    if (control instanceof final IButton button) {
      return button.getRole() == ButtonRole.CANCEL_BUTTON;
    }

    return false;
  }

  private boolean isConfirmButton(final Control<?, ?> control) {
    if (control instanceof final IButton button) {
      return button.getRole() == ButtonRole.CONFIRM_BUTTON;
    }

    return false;
  }
}
