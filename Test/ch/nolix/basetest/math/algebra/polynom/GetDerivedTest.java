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
  void testCase_getDerived_1a() {
    // setup
    final var testUnit = Polynom.withCoefficients(10.0, 0.0, 0.0, 0.0);

    // setup verification
    assertThat(testUnit).hasStringRepresentation("x->10.0x^3");

    // execute
    final var result = testUnit.getDerived();

    // verify
    assertThat(result).hasStringRepresentation("x->30.0x^2");
  }

  @Test
  void testCase_getDerived_1b() {
    // setup
    final var testUnit = Polynom.withCoefficients(10.0, 10.0, 10.0, 10.0);

    // setup verification
    assertThat(testUnit).hasStringRepresentation("x->10.0x^3+10.0x^2+10.0x+10.0");

    // execute
    final var result = testUnit.getDerived();

    // verify
    assertThat(result).hasStringRepresentation("x->30.0x^2+20.0x+10.0");
  }

  @Test
  void testCase_getDerived_1c() {
    // setup
    final var testUnit = Polynom.withCoefficients(10.0, 9.0, 8.0, 7.0);

    // setup verification
    assertThat(testUnit).hasStringRepresentation("x->10.0x^3+9.0x^2+8.0x+7.0");

    // execute
    final var result = testUnit.getDerived();

    // verify
    assertThat(result).hasStringRepresentation("x->30.0x^2+18.0x+8.0");
  }
}
