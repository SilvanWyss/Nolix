/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.matrixtest.matrix;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.algebra.Matrix;

/**
 * @author Silvan Wyss
 */
final class GetInverseTest {
  @Test
  void testCase_getInverse_whenMatrixIs2x2Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 2).setValues(1.0, 2.0, 3.0, 4.0);

    // execute
    final var result = testUnit.getInverse();

    // verify
    final var expectedResult = Matrix.withRowCountAndColumnCount(2, 2).setValues(1.0, 0.0, 0.0, 1.0);
    assertThat(testUnit.getProduct(result)).isEqualTo(expectedResult);
  }

  @Test
  void testCase_getInverse_whenMatrixIs3x3Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(3, 3).setValues(2.0, 6.0, 4.0, 1.0, 5.0, 9.0,
      3.0, 7.0, 8.0);

    // execute
    final var result = testUnit.getInverse();

    // verify
    final var expectedResult = Matrix.withRowCountAndColumnCount(3, 3).setValues(1.0, 0.0, 0.0, 0.0, 1.0,
      0.0, 0.0, 0.0, 1.0);
    assertThat(testUnit.getProduct(result)).isEqualTo(expectedResult);
  }

  @Test
  void testCase_getInverse_whenMatrixIs4x4Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(4, 4).setValues(3.0, 1.0, 7.0, 3.0, 5.0, 9.0,
      8.0, 7.0, 8.0, 6.0, 8.0, 4.0, 5.0,
      9.0, 3.0, 2.0);

    // execute
    final var result = testUnit.getInverse();

    // verify
    final var expectedResult = Matrix.withRowCountAndColumnCount(4, 4).setValues(1.0, 0.0, 0.0, 0.0, 0.0,
      1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0,
      0.0, 0.0, 0.0, 1.0);
    assertThat(testUnit.getProduct(result)).isEqualTo(expectedResult);
  }
}
