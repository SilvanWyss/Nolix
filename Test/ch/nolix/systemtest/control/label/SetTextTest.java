/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.control.label;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.system.control.label.Label;

/**
 * @author Silvan Wyss
 */
final class SetTextTest {
  @Test
  void testCase_setText() {
    // setup
    final var testUnit = new Label();

    // setup verification
    assertThat(testUnit.getText()).isEqualTo("-");

    // execute
    testUnit.setText("Lorem Ipsum");

    // verify
    assertThat(testUnit.getText()).isEqualTo("Lorem Ipsum");
  }

  @Test
  void testCase_setText_whenGivenTextIsEmpty() {
    // setup
    final var testUnit = new Label();

    // execute
    testUnit.setText("");

    // verify
    assertThat(testUnit.getText()).isEqualTo("");
  }

  @Test
  void testCase_setText_whenGivenTextIsNull() {
    // setup
    final var testUnit = new Label();
    testUnit.setText("Lorem Ipsum");

    // execute & verify
    assertThatRunning(() -> testUnit.setText(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given text is null.");

    // verify
    assertThat(testUnit.getText()).isEqualTo("Lorem Ipsum");
  }
}
