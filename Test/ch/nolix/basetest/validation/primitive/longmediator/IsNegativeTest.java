/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.longmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.commontype.stringtool.StringTool;
import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonNegativeArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsNegativeTest {
  @ParameterizedTest
  @ValueSource(ints = { -1, -2, -9, -10, -20, -99, -100, -200, -999 })
  void testCase_isNegative_whenGivenArgumentIsNegative(final int argument) {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", argument);

    // execute & verify
    assertThatRunning(testUnit::isNegative).doesNotThrowException();
  }

  @ParameterizedTest
  @ValueSource(ints = { 0, 1, 2, 9, 10, 20, 99, 100, 200, 999 })
  void testCase_isNegative_whenGivenArgumentIsNotNegative(final int argument) {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", argument);

    // execute & verify
    assertThatRunning(testUnit::isNegative)
      .throwsException()
      .ofType(NonNegativeArgumentException.class)
      .withMessage("The given value " + StringTool.getInSingleQuotes(argument) + " is not negative.");
  }
}
