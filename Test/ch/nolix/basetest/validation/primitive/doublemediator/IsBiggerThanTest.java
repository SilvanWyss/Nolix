/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.doublemediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.validation.primitive.DoubleMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsBiggerThanTest {
  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001, 0.0, 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isBiggerThan_whenGivenArgumentIsBiggerThanTheChosenInfimum(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(() -> testUnit.isBiggerThan(-1001.0)).doesNotThrowException();
  }

  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001, 0.0, 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isBiggerThan_whenGivenArgumentIsNotBiggerThanTheChosenInfimum(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(() -> testUnit.isBiggerThan(1000.0))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given argument '" + argument + "' is not bigger than 1000.0.");
  }

  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001, 0.0, 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isBiggerThan_whenGivenArgumentIsNotThan(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(() -> testUnit.isBiggerThan(-10_000)).doesNotThrowException();
  }
}
