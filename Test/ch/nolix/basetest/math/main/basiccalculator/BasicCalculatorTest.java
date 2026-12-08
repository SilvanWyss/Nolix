/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.main.basiccalculator;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.basic.BasicCalculator;

/**
 * @author Silvan Wyss
 */
final class BasicCalculatorTest {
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
