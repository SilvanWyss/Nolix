/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath.closedinterval;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import ch.nolix.system.math.bigdecimalmath.ClosedInterval;

/**
 * @author Silvan Wyss
 */
final class GetLengthTest {
  @Test
  void testCase_getLength_1A() {
    // define test parameters
    final var scale = 20;

    // setup
    final var testUnit = ClosedInterval.withMinAndMaxAndDecimalPlaceCount(-1.0, -1.0, scale);

    // execute
    final var result = testUnit.getLength();

    // verify
    assertThat(result).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
  }

  @Test
  void testCase_getLength_1B() {
    // define test parameters
    final var scale = 20;

    // setup
    final var testUnit = ClosedInterval.withMinAndMaxAndDecimalPlaceCount(-1.0, 0.0, scale);

    // execute
    final var result = testUnit.getLength();

    // verify
    assertThat(result).isEqualTo(BigDecimal.valueOf(1.0).setScale(scale));
  }

  @Test
  void testCase_getLength_1C() {
    // define test parameters
    final var scale = 20;

    // setup
    final var testUnit = ClosedInterval.withMinAndMaxAndDecimalPlaceCount(-1.0, 1.0, scale);

    // execute
    final var result = testUnit.getLength();

    // verify
    assertThat(result).isEqualTo(BigDecimal.valueOf(2.0).setScale(scale));
  }

  @Test
  void testCase_getLength_whenHasLength0() {
    // define test parameters
    final var scale = 20;

    // setup
    final var testUnit = ClosedInterval.withMinAndMaxAndDecimalPlaceCount(0.0, 0.0, scale);

    // execute
    final var result = testUnit.getLength();

    // verify
    assertThat(result).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
  }
}
