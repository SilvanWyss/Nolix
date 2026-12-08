/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.polynom;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.algebra.Polynom;

/**
 * @author Silvan Wyss
 */
final class WithCoefficientTest {
  @Test
  void testCase_withCoefficient_whenThereAreGiven2Coefficients() {
    // execute
    final var result = Polynom.withCoefficients(2.0, 1.0);

    // verify
    assertThat(result.getDegree()).isEqualTo(1);
    assertThat(result.getCoefficientForDegree(0)).isEqualTo(1.0);
    assertThat(result.getCoefficientForDegree(1)).isEqualTo(2.0);
  }

  @Test
  void testCase_withCoefficient_whenThereAreGiven3Coefficients() {
    // execute
    final var result = Polynom.withCoefficients(3.0, 2.0, 1.0);

    // verify
    assertThat(result.getDegree()).isEqualTo(2);
    assertThat(result.getCoefficientForDegree(0)).isEqualTo(1.0);
    assertThat(result.getCoefficientForDegree(1)).isEqualTo(2.0);
    assertThat(result.getCoefficientForDegree(2)).isEqualTo(3.0);
  }

  @Test
  void testCase_withCoefficient_whenThereIsGiven1Coefficient() {
    // execute
    final var result = Polynom.withCoefficients(1.0);

    // verify
    assertThat(result.getDegree()).isEqualTo(0);
    assertThat(result.getCoefficientForDegree(0)).isEqualTo(1.0);
  }
}
