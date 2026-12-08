/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.matrixtest.matrix;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.algebra.Matrix;
import ch.nolix.base.math.algebra.Vector;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnrepresentingArgumentException;

/**
 * @author Silvan Wyss
 */
final class ToVectorTest {
  @Test
  void testCase_toVector_whenContains1Column() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(4, 1).setValues(1.0, 2.0, 3.0, 4.0);

    // execute
    final var result = testUnit.toVector();

    // verify
    assertThat(result).isEqualTo(Vector.withValues(1.0, 2.0, 3.0, 4.0));
  }

  @Test
  void testCase_toVector_whenContains1Row() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(1, 4).setValues(1.0, 2.0, 3.0, 4.0);

    // execute
    final var result = testUnit.toVector();

    // verify
    assertThat(result).isEqualTo(Vector.withValues(1.0, 2.0, 3.0, 4.0));
  }

  @Test
  void testCase_toVector_whenIs2x2Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 2).setValues(1.0, 2.0, 3.0, 4.0);

    // execute & verify
    assertThatRunning(testUnit::toVector)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given Matrix '[1.0,2.0;3.0,4.0]' does not represent a Vector.");
  }
}
