/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath.complexnumber;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.system.math.bigdecimalmath.ComplexNumber;

/**
 * @author Silvan Wyss
 */
final class ComplexNumberTest {
  @ParameterizedTest
  @CsvSource({
  "0.0, 0.0, 0.0",
  "0.0, 1.0, 1.0",
  "1.0, 0.0, 1.0",
  "3.0, 4.0, 5.0",
  "4.0, 3.0, 5.0"
  })
  void testCase_getMagnitude(
    final double realComponent,
    final double imaginaryComponent,
    final double expectedMagnitude) {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponent(realComponent, imaginaryComponent);

    // execute
    final var result = testUnit.getMagnitude();

    // verify
    assertThat(result).isEqualTo(BigDecimal.valueOf(expectedMagnitude).setScale(20));
  }

  @Test
  void testCase_withDecimalPlaceCount() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(3.0, 2.0, 10);

    // execute
    final var result = testUnit.withDecimalPlaceCount(50);

    // verify
    assertThat(result.getDecimalPlaceCount()).isEqualTo(50);
    assertThat(result.getRealComponent().scale()).isEqualTo(50);
    assertThat(result.getImaginaryComponent().scale()).isEqualTo(50);
  }

  @Test
  void testCase_toString() {
    // setup
    final var testUnit = ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(3.0, 2.0, 5);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("3.00000 + 2.00000i");
  }
}
