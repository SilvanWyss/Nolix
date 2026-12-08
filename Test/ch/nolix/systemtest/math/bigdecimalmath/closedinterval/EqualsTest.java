/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath.closedinterval;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.math.bigdecimalmath.ClosedInterval;

/**
 * @author Silvan Wyss
 */
final class EqualsTest {
  @Test
  void testCase_equals_whenEqualClosedIntervalIsGiven() {
    // setup
    final var testUnit = ClosedInterval.withMinAndMax(0.0, 1.0);

    // execute
    final var result = testUnit.equals(ClosedInterval.withMinAndMax(0.0, 1.0));

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_equals_whenNullIsGiven() {
    // setup
    final ClosedInterval nullClosedInterval = null;
    final var testUnit = ClosedInterval.withMinAndMax(0.0, 1.0);

    // execute
    final var result = testUnit.equals(nullClosedInterval);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenUnequalClosedIntervalIsGiven() {
    // setup
    final var testUnit = ClosedInterval.withMinAndMax(0.0, 1.0);

    // execute
    final var result = testUnit.equals(ClosedInterval.withMinAndMax(-1.0, 0.0));

    // verify
    assertThat(result).isFalse();
  }
}
