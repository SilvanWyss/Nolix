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
final class ToStringTest {
  @Test
  void testCase_toString() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("(2.0,5.0,10.0,-3.0,-8.0,0.0)");
  }

  @Test
  void testCase_toString_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("()");
  }
}
