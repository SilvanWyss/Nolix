/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.commontype.stringtool.StringTool;
import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsOutOfRangeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.BiggerArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonNegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonPositiveArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;

/**
 * @author Silvan Wyss
 */
final class LongMediatorTest {
  @ParameterizedTest
  @ValueSource(ints = {
  0, // The argument is the min.
  50, // The given argument is the midpoint.
  100 // The argument is the max.
  })
  void testCase_isBetween_whenGivenArgumentIsBetweenTheGivenMinAndMax(final int argument) {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", argument);

    // execute & verify
    assertThatRunning(() -> testUnit.isBetween(0, 100)).doesNotThrowException();
  }

  @Test
  void testCase_isBetween_whenGivenArgumentIsBiggerThanTheGivenMax() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 120);

    // execute & verify
    assertThatRunning(() -> testUnit.isBetween(0, 100))
      .throwsException()
      .ofType(ArgumentIsOutOfRangeException.class)
      .withMessage("The given value '120' is not in [0, 100].");
  }

  @Test
  void testCase_isBetween_whenGivenArgumentIsSmallerThanTheGivenMin() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", -20);

    // execute & verify
    assertThatRunning(() -> testUnit.isBetween(0, 100))
      .throwsException()
      .ofType(ArgumentIsOutOfRangeException.class)
      .withMessage("The given value '-20' is not in [0, 100].");
  }

  @Test
  void testCase_isBiggerThan_whenGivenArgumentEqualsTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 100);

    // verify & execution
    assertThatRunning(() -> testUnit.isBiggerThan(100))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given value '100' is not bigger than 100.");
  }

  @Test
  void testCase_isBiggerThan_whenGivenArgumentIsBiggerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 120);

    // verify & execution
    assertThatRunning(() -> testUnit.isBiggerThan(100)).doesNotThrowException();
  }

  @Test
  void testCase_isBiggerThan_whenGivenArgumentIsSmallerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 20);

    // verify & execution
    assertThatRunning(() -> testUnit.isBiggerThan(100))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given value '20' is not bigger than 100.");
  }

  @Test
  void testCase_isBiggerThanOrEquals_whenGivenArgumentEqualsTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 100);

    // verify & execution
    assertThatRunning(() -> testUnit.isBiggerThanOrEquals(100)).doesNotThrowException();
  }

  @Test
  void testCase_isBiggerThanOrEquals_whenGivenArgumentIsBiggerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 120);

    // verify & execution
    assertThatRunning(() -> testUnit.isBiggerThanOrEquals(100)).doesNotThrowException();
  }

  @Test
  void testCase_isBiggerThanOrEquals_whenGivenArgumentIsSmallerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 20);

    // verify & execution
    assertThatRunning(() -> testUnit.isBiggerThanOrEquals(100))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given value '20' is not bigger than or equal to 100.");
  }

  @Test
  void testCase_isEqualTo_whenGivenArgumenIsBiggerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 10);

    // execute & verify
    assertThatRunning(() -> testUnit.isEqualTo(9))
      .throwsException()
      .ofType(UnequalArgumentException.class);
  }

  @Test
  void testCase_isEqualTo_whenGivenArgumentEqualsTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 10);

    // execute & verify
    assertThatRunning(() -> testUnit.isEqualTo(10)).doesNotThrowException();
  }

  @Test
  void testCase_isEqualToAnyOf_whenGivenArgumentDoesNotEqualAny() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 10);

    // execute
    assertThatRunning(() -> testUnit.isEqualToAnyOf(15, 20, 25, 30))
      .throwsException()
      .ofType(InvalidArgumentException.class);
  }

  @Test
  void testCase_isEqualToAnyOf_whenGivenArgumentEqualsAny() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 10);

    // execute
    assertThatRunning(() -> testUnit.isEqualToAnyOf(5, 10, 15, 20)).doesNotThrowException();
  }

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

  @Test
  void testCase_isSmallerThan_whenGivenArgumentEqualsTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 100);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThan(100))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given value '100' is not smaller than 100.");
  }

  @Test
  void testCase_isSmallerThan_whenGivenArgumentIsBiggerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 120);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThan(100))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given value '120' is not smaller than 100.");
  }

  @Test
  void testCase_isSmallerThan_whenGivenArgumentIsSmallerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 20);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThan(100)).doesNotThrowException();
  }

  @Test
  void testCase_isSmallerThanOrEquals_whenGivenArgumentEqualsTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 100);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThanOrEquals(100)).doesNotThrowException();
  }

  @Test
  void testCase_isSmallerThanOrEquals_whenGivenArgumentIsBiggerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 120);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThanOrEquals(100))
      .throwsException()
      .ofType(BiggerArgumentException.class)
      .withMessage("The given value '120' is bigger than 100.");
  }

  @Test
  void testCase_isSmallerThanOrEquals_whenGivenArgumentIsSmallerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 20);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThanOrEquals(100)).doesNotThrowException();
  }
}
