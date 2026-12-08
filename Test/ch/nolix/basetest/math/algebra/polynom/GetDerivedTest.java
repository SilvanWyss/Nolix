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
final class GetDerivedTest {
  @Test
  void testCase_getDerived_1A() {
    // setup
    final var testUnit = Polynom.withCoefficients(3.0, 0.0, 0.0);

    // setup verification
    assertThat(testUnit).hasStringRepresentation("x->3.0x^2");

    // execute
    final var result = testUnit.getDerived();

    // verify
    assertThat(result).hasStringRepresentation("x->6.0x");
  }

  @Test
  void testCase_getDerived_1B() {
    // setup
    final var testUnit = Polynom.withCoefficients(3.0, 3.0, 3.0);

    // setup verification
    assertThat(testUnit).hasStringRepresentation("x->3.0x^2+3.0x+3.0");

    // execute
    final var result = testUnit.getDerived();

    // verify
    assertThat(result).hasStringRepresentation("x->6.0x+3.0");
  }

  @Test
  void testCase_getDerived_1C() {
    // setup
    final var testUnit = Polynom.withCoefficients(3.0, 2.0, 1.0);

    // setup verification
    assertThat(testUnit).hasStringRepresentation("x->3.0x^2+2.0x+1.0");

    // execute
    final var result = testUnit.getDerived();

    // verify
    assertThat(result).hasStringRepresentation("x->6.0x+2.0");
  }
}
