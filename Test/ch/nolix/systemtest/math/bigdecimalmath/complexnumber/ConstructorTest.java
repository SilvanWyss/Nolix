/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath.complexnumber;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.Test;

import ch.nolix.system.math.bigdecimalmath.ComplexNumber;

/**
 * @author Silvan Wyss
 */
final class ConstructorTest {
  @Test
  void testCase_constructor_1a() {
    // execute
    final var result = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 0.0);

    // verify
    assertThat(result.getRealComponent().doubleValue()).isEqualTo(0.0);
    assertThat(result.getImaginaryComponent().doubleValue()).isEqualTo(0.0);
  }

  @Test
  void testCase_constructor_1b() {
    // execute
    final var result = ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0);

    // verify
    assertThat(result.getRealComponent().doubleValue()).isEqualTo(1.0);
    assertThat(result.getImaginaryComponent().doubleValue()).isEqualTo(0.0);
  }

  @Test
  void testCase_constructor_1c() {
    // execute
    final var result = ComplexNumber.withRealComponentAndImaginaryComponent(0.0, 1.0);

    // verify
    assertThat(result.getRealComponent().doubleValue()).isEqualTo(0.0);
    assertThat(result.getImaginaryComponent().doubleValue()).isEqualTo(1.0);
  }

  @Test
  void testCase_constructor_2a() {
    // execute
    final var realComponent = new BigDecimal("3.14159265359").setScale(5, RoundingMode.HALF_UP);
    final var imaginaryComponent = new BigDecimal("2.71828182846").setScale(10, RoundingMode.HALF_UP);

    // execute
    final var result = ComplexNumber.withRealComponentAndImaginaryComponent(realComponent, imaginaryComponent);

    // verify
    assertThat(result.getDecimalPlaceCount()).isEqualTo(10);
    assertThat(result.getRealComponent()).hasStringRepresentation("3.1415900000");
    assertThat(result.getImaginaryComponent()).hasStringRepresentation("2.7182818285");
  }

  @Test
  void testCase_constructor_2b() {
    // execute
    final var realComponent = new BigDecimal("3.14159265359").setScale(10, RoundingMode.HALF_UP);
    final var imaginaryComponent = new BigDecimal("2.71828182846").setScale(5, RoundingMode.HALF_UP);

    // execute
    final var result = ComplexNumber.withRealComponentAndImaginaryComponent(realComponent, imaginaryComponent);

    // verify
    assertThat(result.getDecimalPlaceCount()).isEqualTo(10);
    assertThat(result.getRealComponent()).hasStringRepresentation("3.1415926536");
    assertThat(result.getImaginaryComponent()).hasStringRepresentation("2.7182800000");
  }
}
