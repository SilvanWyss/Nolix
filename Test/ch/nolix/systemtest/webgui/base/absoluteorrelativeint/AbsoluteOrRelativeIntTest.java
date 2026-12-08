/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.base.absoluteorrelativeint;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.system.webgui.base.AbsoluteOrRelativeInt;

/**
 * @author Silvan Wyss
 */
final class AbsoluteOrRelativeIntTest {
  @Test
  void testCase_getAbsoluteValue_whenIsRelative() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withPercentage(0.2);

    // execute & verify
    assertThatRunning(testUnit::getAbsoluteValue)
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class)
      .withMessage("The given AbsoluteOrRelativeInt 'AbsoluteOrRelativeInt(20%)' does not have a absolute value.");
  }

  @Test
  void testCase_getPercentage_whenIsAbsolute() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withIntValue(500);

    // execute & verify
    assertThatRunning(testUnit::getPercentage)
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class)
      .withMessage("The given AbsoluteOrRelativeInt 'AbsoluteOrRelativeInt(500)' does not have a percentage.");
  }

  @Test
  void testCase_withIntValue() {
    // execute
    final var result = AbsoluteOrRelativeInt.withIntValue(500);

    // verify
    assertThat(result.isAbsolute()).isTrue();
    assertThat(result.getAbsoluteValue()).isEqualTo(500);
  }
}
