/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.vectortest.vector;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.algebra.Vector;

/**
 * @author Silvan Wyss
 */
final class EqualsTest {
  @Test
  void testCase_equals_whenDoesNotEqual() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var vector = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 1.0);

    // execute
    final var result = testUnit.equals(vector);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenEquals() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var vector = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.equals(vector);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_equals_whenIsEmptyAndDoesNotEqual() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;
    final var vector = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 1.0);

    // execute
    final var result = testUnit.equals(vector);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenIsEmptyAndEquals() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;
    final var vector = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.equals(vector);

    // verify
    assertThat(result).isTrue();
  }
}
