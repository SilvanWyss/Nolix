/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.matrixtest.matrix;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.algebra.Matrix;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;

/**
 * @author Silvan Wyss
 */
final class AppendAtBottomTest {
  @Test
  void testCase_appendAtBottom() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 3).setValues(10, 11.0, 12.0, 20.0, 21.0,
      22.0);

    // setup verification
    final var expectedResult = Matrix.withRowCountAndColumnCount(3, 3).setValues(10, 11.0, 12.0, 20.0, 21.0,
      22.0, 30.0, 31.0, 32.0);

    // execute
    testUnit.appendAtBottom(30.0, 31.0, 32.0);

    // verify
    assertThat(testUnit).isEqualTo(expectedResult);
  }

  @Test
  void testCase_appendAtBottom_whenTheNumberOfTheGivenValuesDoesNotEqualTheNumberOfColumns() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 3).setValues(10, 11.0, 12.0, 20.0, 21.0,
      22.0);

    // execute
    assertThatRunning(() -> testUnit.appendAtBottom(30.0, 31.0, 32.0, 33.0))
      .throwsException()
      .ofType(UnequalArgumentException.class);
  }
}
