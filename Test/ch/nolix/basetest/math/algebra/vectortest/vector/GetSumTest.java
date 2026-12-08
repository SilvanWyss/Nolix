/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.vectortest.vector;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.algebra.Vector;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class GetSumTest {
  @Test
  void testCase_getSum_1A() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var addend = Vector.withValues(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);

    // execute
    final var result = testUnit.getSum(addend);

    // verify
    assertThat(result).hasStringRepresentation("(2.0,5.0,10.0,-3.0,-8.0,0.0)");
  }

  @Test
  void testCase_getSum_1B() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var addend = Vector.withValues(1.0, 1.0, 1.0, 1.0, 1.0, 1.0);

    // execute
    final var result = testUnit.getSum(addend);

    // verify
    assertThat(result).hasStringRepresentation("(3.0,6.0,11.0,-2.0,-7.0,1.0)");
  }

  @Test
  void testCase_getSum_whenGivenAddendHasNotSameSize() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var addend = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0);

    // execute & verify
    assertThatRunning(() -> testUnit.getSum(addend))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage(
        "The given Vector '(2.0,5.0,10.0,-3.0,-8.0)' does not have the same size (which is 5) as "
        + "the current Vector (which has the size 6).");
  }

  @Test
  void testCase_getSum_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;
    final var addend = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.getSum(addend);

    // verify
    assertThat(result).hasStringRepresentation("()");
  }
}
