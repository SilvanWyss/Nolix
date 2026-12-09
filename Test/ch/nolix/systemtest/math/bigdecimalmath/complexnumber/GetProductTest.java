/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath.complexnumber;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.math.bigdecimalmath.ComplexNumber;

/**
 * @author Silvan Wyss
 */
final class GetProductTest {
  @Test
  void testCase_getProduct_1a() {
    // define test parameters
    final var factor = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0);

    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0);

    // execute
    final var result = testUnit.getProduct(factor);

    // verify
    assertThat(result).isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0));
  }

  @Test
  void testCase_getProduct_1b() {
    // define test parameters
    final var factor = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0);

    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0);

    // execute
    final var result = testUnit.getProduct(factor);

    // verify
    assertThat(result).isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0));
  }
}
