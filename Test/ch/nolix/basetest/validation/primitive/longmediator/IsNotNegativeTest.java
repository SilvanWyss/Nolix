/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.longmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsNotNegativeTest {
  @Test
  void testCase_isNotNegative_whenGivenArgumentIs0() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 0);

    // execute & verify
    assertThatRunning(testUnit::isNotNegative).doesNotThrowException();
  }

  @Test
  void testCase_isNotNegative_whenGivenArgumentIs1() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 1);

    // execute & verify
    assertThatRunning(testUnit::isNotNegative).doesNotThrowException();
  }

  @Test
  void testCase_isNotNegative_whenGivenArgumentIsNegative() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", -1);

    // execute & verify
    assertThatRunning(testUnit::isNotNegative)
      .throwsException()
      .ofType(NegativeArgumentException.class)
      .withMessage("The given value '-1' is negative.");
  }
}
