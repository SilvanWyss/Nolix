/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.templatetest.webgui.dialog;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.systemapi.control.label.ILabel;
import ch.nolix.systemapi.control.label.LabelRole;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.main.LayerRole;
import ch.nolix.template.webgui.dialog.WaitDialogBuilder;

/**
 * @author Silvan Wyss
 */
final class WaitDialogBuilderTest {
  @Test
  void testCase_build() {
    // setup
    final var testUnit = new WaitDialogBuilder();

    // execute
    final var result = testUnit.build();

    // verify
    assertThat(result.getRole()).is(LayerRole.DIALOG_LAYER);
    final var controls = result.getStoredControls();
    assertThat(controls).contains(this::isMainLabel);
  }

  private boolean isMainLabel(final Control<?, ?> control) {
    if (control instanceof final ILabel label) {
      return label.getRole() == LabelRole.MAIN_LABEL;
    }

    return false;
  }
}
