/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.main.basiccalculator;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.math.basic.BasicCalculator;

/**
 * @author Silvan Wyss
 */
final class GetAbsoluteValueTest {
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
}
