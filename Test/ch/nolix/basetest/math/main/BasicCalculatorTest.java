/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.main;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.math.basic.BasicCalculator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;

/**
 * @author Silvan Wyss
 */
final class BasicCalculatorTest {
  @ParameterizedTest
  @CsvSource({
  "-1.0, -1.0, 0.0",
  "-1.0, -0.5, 0.5",
  "-1.0, 0.0, 1.0",
  "-1.0, 0.5, 1.5",
  "-1.0, 1.0, 2.0",
  "0.0, -1.0, 1.0",
  "0.0, -0.5, 0.5",
  "0.0, 0.0, 0.0",
  "0.0, 0.5, 0.5",
  "0.0, 1.0, 1.0",
  "1.0, -1.0, 2.0",
  "1.0, -0.5, 1.5",
  "1.0, 0.0, 1.0",
  "1.0, 0.5, 0.5",
  "1.0, 1.0, 0.0"
  })
  void testCase_getAbsoluteDifference(
    final double value1,
    final double value2,
    final double expectedAbsoluteDifference) {
    // setup
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getAbsoluteDifference(value1, value2);

    // validation
    assertThat(result).isEqualTo(expectedAbsoluteDifference);
  }

  @ParameterizedTest
  @CsvSource({
  "-1, -1, 0",
  "-1, 0, 1",
  "-1, 1, 2",
  "0, -1, 1",
  "0, 0, 0",
  "0, 1, 1",
  "1, -1, 2",
  "1, 0, 1",
  "1, 1, 0"
  })
  void testCase_getAbsoluteDifference(final int value1, final int value2, final int expectedAbsoluteDifference) {
    // setup
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getAbsoluteDifference(value1, value2);

    // validation
    assertThat(result).isEqualTo(expectedAbsoluteDifference);
  }

  @ParameterizedTest
  @CsvSource({
  "-1, -1, 0",
  "-1, 0, 1",
  "-1, 1, 2",
  "0, -1, 1",
  "0, 0, 0",
  "0, 1, 1",
  "1, -1, 2",
  "1, 0, 1",
  "1, 1, 0"
  })
  void testCase_getAbsoluteDifference(final long value1, final long value2, final long expectedAbsoluteDifference) {
    // setup
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getAbsoluteDifference(value1, value2);

    // validation
    assertThat(result).isEqualTo(expectedAbsoluteDifference);
  }

  @ParameterizedTest
  @CsvSource({
  "-1.0, 1.0",
  "-0.5, 0.5",
  "0.0, 0.0",
  "0.5, 0.5",
  "1.0, 1.0"
  })
  void testCase_getAbsoluteValue(final double value, final double expectedAbsoluteValue) {
    // setup
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getAbsoluteValue(value);

    // validation
    assertThat(result).isEqualTo(expectedAbsoluteValue);
  }

  @ParameterizedTest
  @CsvSource({
  "-1, 1",
  "0, 0",
  "1, 1"
  })
  void testCase_getAbsoluteValue(final int value, final int expectedAbsoluteValue) {
    // setup
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getAbsoluteValue(value);

    // validation
    assertThat(result).isEqualTo(expectedAbsoluteValue);
  }

  @ParameterizedTest
  @CsvSource({
  "-1, 1",
  "0, 0",
  "1, 1"
  })
  void testCase_getAbsoluteValue(final long value, final long expectedAbsoluteValue) {
    // setup
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getAbsoluteValue(value);

    // validation
    assertThat(result).isEqualTo(expectedAbsoluteValue);
  }

  @Test
  void testCase_getAverage() {
    // setup
    final var values = ImmutableList.withElements(80.0, 90.0, 100.0, 110.0, 120.0);
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getAverage(values);

    // verify
    assertThat(result).isEqualTo(100.0);
  }

  @Test
  void testCase_getAverage_whenGivenIterableIsEmpty() {
    // setup
    final ImmutableList<Double> values = ImmutableList.createEmpty();
    final var testUnit = new BasicCalculator();

    // execute
    assertThatRunning(() -> testUnit.getAverage(values))
      .throwsException()
      .ofType(EmptyArgumentException.class)
      .withMessageThatMatches("The given values is empty.");
  }

  @Test
  void testCase_getMax() {
    // setup
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getMax(-2.0, -1.0, 0.0, 1.0, 2.0);

    // validation
    assertThat(result).isEqualTo(2.0);
  }

  @Test
  void testCase_getMin() {
    // setup
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getMin(-2.0, -1.0, 0.0, 1.0, 2.0);

    // validation
    assertThat(result).isEqualTo(-2.0);
  }
}
