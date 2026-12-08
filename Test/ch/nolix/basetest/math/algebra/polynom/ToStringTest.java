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
final class ToStringTest {
  @Test
  void testCase_toString_whenIsZeroPolynom() {
    // setup
    final var testUnit = Polynom.ZERO_POLYNOM;

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("x->0.0");
  }

  @Test
  void testCase_toString_whenThereAreGiven2Coefficients() {
    // setup
    final var testUnit = Polynom.withCoefficients(2.0, 1.0);

    // execute
    final var result = testUnit.toString();

    // execute
    assertThat(result).isEqualTo("x->2.0x+1.0");
  }

  @Test
  void testCase_toString_whenThereAreGiven3Coefficients() {
    // setup
    final var testUnit = Polynom.withCoefficients(3.0, 2.0, 1.0);

    // execute
    final var result = testUnit.toString();

    // execute
    assertThat(result).isEqualTo("x->3.0x^2+2.0x+1.0");
  }

  @Test
  void testCase_toString_whenThereIsGiven1Coefficient() {
    // setup
    final var testUnit = Polynom.withCoefficients(1.0);

    // execute
    final var result = testUnit.toString();

    // execute
    assertThat(result).isEqualTo("x->1.0");
  }
}
