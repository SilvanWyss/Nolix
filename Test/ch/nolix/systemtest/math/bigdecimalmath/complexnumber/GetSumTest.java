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
final class GetSumTest {
  @Test
  void testCase_getSum_1A() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, -1.0);

    // execute & verify
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-2.0, -2.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-2.0, -1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-2.0, 0.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, -2.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, -1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 0.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, -2.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, -1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0));
  }

  @Test
  void testCase_getSum_1B() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0);

    // execute & verify
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, -1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 0.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, -1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, -1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0));
  }

  @Test
  void testCase_getSum_1C() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0);

    // execute & verify
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(-1.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 2.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 2.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, -1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(2.0, 0.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(2.0, 1.0));
    assertThat(testUnit.getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0)))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(2.0, 2.0));
  }
}
