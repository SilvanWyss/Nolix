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
final class GetIntegratedTest {
  @Test
  void testCase_getIntegrated_1A() {
    // setup
    final var testUnit = Polynom.withCoefficients(3.0, 0.0, 0.0);

    // setup verification
    assertThat(testUnit).hasStringRepresentation("x->3.0x^2");

    // execute
    final var result = testUnit.getIntegrated();

    // verify
    assertThat(result).hasStringRepresentation("x->x^3");
  }

  @Test
  void testCase_getIntegrated_1B() {
    // setup
    final var testUnit = Polynom.withCoefficients(3.0, 2.0, 1.0);

    // setup verification
    assertThat(testUnit).hasStringRepresentation("x->3.0x^2+2.0x+1.0");

    // execute
    final var result = testUnit.getIntegrated();

    // verify
    assertThat(result).hasStringRepresentation("x->x^3+x^2+1.0x");
  }
}
