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
final class IsPureImaginaryTest {
  @Test
  void testCase_isPureImaginary_whenGivenComplexNumberIsNotPureImaginary_1() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(1.0, -1.0);

    // execute
    final var result = testUnit.isPureImaginary();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isPureImaginary_whenGivenComplexNumberIsNotPureImaginary_2() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0);

    // execute
    final var result = testUnit.isPureImaginary();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isPureImaginary_whenGivenComplexNumberIsNotPureImaginary_3() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0);

    // execute
    final var result = testUnit.isPureImaginary();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isPureImaginary_whenGivenComplexNumberIsPureImaginary_1() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, -1.0);

    // execute
    final var result = testUnit.isPureImaginary();

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_isPureImaginary_whenGivenComplexNumberIsPureImaginary_2() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0);

    // execute
    final var result = testUnit.isPureImaginary();

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_isPureImaginary_whenGivenComplexNumberIsPureImaginary_3() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 1.0);

    // execute
    final var result = testUnit.isPureImaginary();

    // verify
    assertThat(result).isTrue();
  }
}
