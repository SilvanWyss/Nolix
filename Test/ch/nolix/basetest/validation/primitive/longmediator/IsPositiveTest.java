/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.longmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonPositiveArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsPositiveTest {
  @Test
  void testCase_isPositive_whenGivenArgumentIs0() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 0);

    // execute & verify
    assertThatRunning(testUnit::isPositive)
      .throwsException()
      .ofType(NonPositiveArgumentException.class)
      .withMessage("The given value '0' is not positive.");
  }

  @Test
  void testCase_isPositive_whenGivenArgumentIs1() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 1);

    // execute & verify
    assertThatRunning(testUnit::isPositive).doesNotThrowException();
  }

  @Test
  void testCase_isPositive_whenGivenArgumentIsMinus1() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", -1);

    // execute & verify
    assertThatRunning(testUnit::isPositive)
      .throwsException()
      .ofType(NonPositiveArgumentException.class)
      .withMessage("The given value '-1' is not positive.");
  }
}
