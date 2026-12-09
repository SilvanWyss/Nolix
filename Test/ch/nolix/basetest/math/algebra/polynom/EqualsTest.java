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
final class EqualsTest {
  @Test
  void testCase_equals_whenGivenObjectDoesNotEqual_1a() {
    // setup
    final var testUnit = Polynom.withCoefficients(1.0, 2.0, 3.0, 4.0, 5.0, 6.0);
    final var object = Polynom.withCoefficients(1.0, 2.0, 3.0, 4.0, 5.0);

    // execute
    final var result = testUnit.equals(object);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenGivenObjectDoesNotEqual_1b() {
    // setup
    final var testUnit = Polynom.withCoefficients(1.0, 2.0, 3.0, 4.0, 5.0, 6.0);
    final var object = Polynom.withCoefficients(1.0, 2.0, 3.0, 4.0, 5.0, 7.0);

    // execute
    final var result = testUnit.equals(object);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenGivenObjectEquals() {
    // setup
    final var testUnit = Polynom.withCoefficients(1.0, 2.0, 3.0, 4.0, 5.0, 6.0);
    final var object = Polynom.withCoefficients(1.0, 2.0, 3.0, 4.0, 5.0, 6.0);

    // execute
    final var result = testUnit.equals(object);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_equals_whenGivenObjectIsNull() {
    // setup
    final var testUnit = Polynom.withCoefficients(1.0, 2.0, 3.0, 4.0, 5.0, 6.0);

    // execute
    final var result = testUnit.equals(null);

    // verify
    assertThat(result).isFalse();
  }
}
