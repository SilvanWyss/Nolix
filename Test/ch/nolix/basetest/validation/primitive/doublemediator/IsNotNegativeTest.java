/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.doublemediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.validation.primitive.DoubleMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsNotNegativeTest {
  @ParameterizedTest
  @ValueSource(doubles = { 0.0, 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isNotNegative_whenGivenArgumentIsNotNegative(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(testUnit::isNotNegative).doesNotThrowException();
  }

  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001 })
  void testCase_isNotNegative_wheTheGivenArgumentIsNegative(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(testUnit::isNotNegative)
      .throwsException()
      .ofType(NegativeArgumentException.class)
      .withMessage("The given argument '" + argument + "' is negative.");
  }
}
