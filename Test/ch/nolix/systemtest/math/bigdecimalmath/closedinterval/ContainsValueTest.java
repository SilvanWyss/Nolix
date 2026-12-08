/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath.closedinterval;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.system.math.bigdecimalmath.ClosedInterval;

/**
 * @author Silvan Wyss
 */
final class ContainsValueTest {
  @ParameterizedTest
  @CsvSource({
  "0.0, 1.0, 0.0", //value = min
  "0.0, 1.0, 1.0", //value = max
  "0.0, 1.0, 0.5", //value = mid point
  })
  void testCase_containsValue_whenContainsTheGivenValue(final double min, final double max, final double value) {
    // setup
    final var testUnit = ClosedInterval.withMinAndMax(min, max);
    final var valueAsBigDecimal = BigDecimal.valueOf(value);

    // execute
    final var result = testUnit.containsValue(valueAsBigDecimal);

    // verify
    assertThat(result).isTrue();
  }

  @ParameterizedTest
  @CsvSource({
  "0.0, 1.0, -1.0", // The given value is smaller than min.
  "0.0, 1.0, 2.0", // The given value is bigger than max.
  })
  void testCase_containsValue_whenDoesNotContainTheGivenValue(final double min, final double max, final double value) {
    // setup
    final var testUnit = ClosedInterval.withMinAndMax(min, max);
    final var valueAsBigDecimal = BigDecimal.valueOf(value);

    // execute
    final var result = testUnit.containsValue(valueAsBigDecimal);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_containsValue_whenNullIsGiven() {
    // setup
    final var testUnit = ClosedInterval.withMinAndMax(0.0, 1.0);

    // execute
    final var result = testUnit.containsValue(null);

    // verify
    assertThat(result).isFalse();
  }
}
