/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.validation.primitive.DoubleMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonPositiveArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.SmallerArgumentException;

/**
 * @author Silvan Wyss
 */
final class DoubleMediatorTest {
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

  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001, 0.0, 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isNotSmallerThan_whenGivenArgumentIsNotSmallerThanTheChosenMin(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(() -> testUnit.isNotSmallerThan(-1000.0)).doesNotThrowException();
  }

  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001, 0.0, 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isNotSmallerThan_whenGivenArgumentIsSmallerThanTheChosenMin(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(() -> testUnit.isNotSmallerThan(1001.0))
      .throwsException()
      .ofType(SmallerArgumentException.class)
      .withMessageThatMatches("The given argument '" + argument + "' is smaller than 1001.0.");
  }

  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001, 0.0 })
  void testCase_isPositive_whenGivenArgumentIsNotPositive(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(testUnit::isPositive)
      .throwsException()
      .ofType(NonPositiveArgumentException.class)
      .withMessage("The given argument '" + argument + "' is not positive.");
  }

  @ParameterizedTest
  @ValueSource(doubles = { 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isPositive_whenGivenArgumentIsPositive(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(testUnit::isPositive).doesNotThrowException();
  }
}
