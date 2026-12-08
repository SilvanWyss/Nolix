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
final class GetHalfsTest {
  @Test
  void testCase_getHalfs_1A() {
    // define test parameters
    final var scale = 20;

    // setup
    final var testUnit = ClosedInterval.withMinAndMaxAndDecimalPlaceCount(-1.0, 1.0, scale);

    // execute
    final var result = testUnit.getHalfs();

    // verify
    assertThat(result.getStoredElement1().getMin()).isEqualTo(BigDecimal.valueOf(-1.0).setScale(scale));
    assertThat(result.getStoredElement1().getMax()).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
    assertThat(result.getStoredElement2().getMin()).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
    assertThat(result.getStoredElement2().getMax()).isEqualTo(BigDecimal.valueOf(1.0).setScale(scale));
  }

  @Test
  void testCase_getHalfs_1B() {
    // define test parameters
    final var scale = 20;

    // setup
    final var testUnit = ClosedInterval.withMinAndMaxAndDecimalPlaceCount(0.0, 1.0, scale);

    // execute
    final var result = testUnit.getHalfs();

    // verify
    assertThat(result.getStoredElement1().getMin()).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
    assertThat(result.getStoredElement1().getMax()).isEqualTo(BigDecimal.valueOf(0.5).setScale(scale));
    assertThat(result.getStoredElement2().getMin()).isEqualTo(BigDecimal.valueOf(0.5).setScale(scale));
    assertThat(result.getStoredElement2().getMax()).isEqualTo(BigDecimal.valueOf(1.0).setScale(scale));
  }

  @Test
  void testCase_getHalfs_whenHasLength0() {
    // define test parameters
    final var scale = 20;

    // setup
    final var testUnit = ClosedInterval.withMinAndMaxAndDecimalPlaceCount(0.0, 0.0, scale);

    // execute
    final var result = testUnit.getHalfs();

    // verify
    assertThat(result.getStoredElement1().getMin()).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
    assertThat(result.getStoredElement1().getMax()).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
    assertThat(result.getStoredElement2().getMin()).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
    assertThat(result.getStoredElement2().getMax()).isEqualTo(BigDecimal.valueOf(0.0).setScale(scale));
  }
}
