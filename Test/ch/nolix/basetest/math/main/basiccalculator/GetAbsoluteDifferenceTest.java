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
final class GetAbsoluteDifferenceTest {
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
}
