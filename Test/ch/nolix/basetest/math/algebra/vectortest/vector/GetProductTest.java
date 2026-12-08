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
final class GetProductTest {
  @Test
  void testCase_getProduct() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.getProduct(2.5);

    // verify
    assertThat(result).hasStringRepresentation("(5.0,12.5,25.0,-7.5,-20.0,0.0)");
  }

  @Test
  void testCase_getProduct_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.getProduct(2.5);

    // verify
    assertThat(result).hasStringRepresentation("()");
  }
}
