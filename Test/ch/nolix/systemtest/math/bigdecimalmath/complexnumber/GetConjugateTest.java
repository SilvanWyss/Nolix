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
final class GetConjugateTest {
  @Test
  void testCase_getConjugate_1a() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0);

    // execute
    final var result = testUnit.getConjugate();

    // verify
    assertThat(result).isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0));
  }

  @Test
  void testCase_getConjugate_1b() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 1.0);

    // execute
    final var result = testUnit.getConjugate();

    // verify
    assertThat(result).isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(0.0, -1.0));
  }

  @Test
  void testCase_getConjugate_1c() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0);

    // execute
    final var result = testUnit.getConjugate();

    // verify
    assertThat(result).isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0));
  }

  @Test
  void testCase_getConjugate_1d() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 1.0);

    // execute
    final var result = testUnit.getConjugate();

    // verify
    assertThat(result).isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, -1.0));
  }
}
