/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath.closedinterval;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.system.math.bigdecimalmath.ClosedInterval;

/**
 * @author Silvan Wyss
 */
final class ClosedIntervalTest {
  @ParameterizedTest
  @CsvSource({
  "-2.0, -1.0, false", //When the given ClosedInterval is before.
  "2.0, 3.0, false", //When the given ClosedInterval is after.
  "0.0, 1.0, true", //When the given ClosedInterval equals.
  "-1.0, 2.0, true", //When the given ClosedInterval encloses.
  "0.25, 0.75, true", //When the given ClosedInterval is enclosed.
  "-1.0, 0.25, true", //When the given ClosedInterval only intersects with the min.
  "0.75, 2.0, true", //When the given ClosedInterval only intersects with the max.
  })
  void testCase_intersectsWithClosedInterval(final double min, final double max, final boolean expectedResult) {
    // setup
    final var closedInterval = ClosedInterval.withMinAndMax(0.0, 1.0);
    final var testUnit = ClosedInterval.withMinAndMax(min, max);

    // execute
    final var result = testUnit.intersectsWithClosedInterval(closedInterval);

    // verify
    assertThat(result).is(expectedResult);
  }

  @Test
  void testCase_toString() {
    // setup
    final var testUnit = ClosedInterval.withMinAndMaxAndDecimalPlaceCount(-1.0, 1.0, 5);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("[-1.00000, 1.00000]");
  }
}
