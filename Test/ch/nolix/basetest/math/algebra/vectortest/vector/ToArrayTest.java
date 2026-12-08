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
final class ToArrayTest {
  @Test
  void testCase_toArray() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.toArray();

    // verify
    assertThat(result.length).isEqualTo(6);
    assertThat(result[0]).isEqualTo(2.0);
    assertThat(result[1]).isEqualTo(5.0);
    assertThat(result[2]).isEqualTo(10.0);
    assertThat(result[3]).isEqualTo(-3.0);
    assertThat(result[4]).isEqualTo(-8.0);
    assertThat(result[5]).isEqualTo(0.0);
  }

  @Test
  void testCase_toArray_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.toArray();

    // verify
    assertThat(result.length).isEqualTo(0);
  }
}
