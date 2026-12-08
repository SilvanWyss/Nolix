/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.control.textbox;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.textbox.Textbox;
import ch.nolix.systemapi.control.textbox.ITextbox;
import ch.nolix.systemtest.webgui.main.ControlTest;

/**
 * @author Silvan Wyss
 */
final class TextboxTest extends ControlTest<ITextbox> {
  /**
   * {@inheritDoc}
   */
  @Override
  protected ITextbox createTestUnit() {
    return new Textbox();
  }

  @Test
  void testCase_emptyText() {
    // setup
    final var testUnit = new Textbox();
    testUnit.setText("Lorem ipsum");

    // execute
    testUnit.emptyText();

    // verify
    assertThat(testUnit.getText()).isEmpty();
  }
}
