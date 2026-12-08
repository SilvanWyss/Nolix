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
final class MatrixTest {
  @Test
  void testCase_appendAtRight() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 2).setValues(1.0, 1.0, 2.0, 2.0);
    final var matrix = Matrix.withRowCountAndColumnCount(2, 2).setValues(5.0, 5.0, 6.0, 6.0);

    // execute
    testUnit.appendAtRight(matrix);

    // verify
    final var expectedResult = Matrix.withRowCountAndColumnCount(2, 4).setValues(1.0, 1.0, 5.0, 5.0, 2.0,
      2.0, 6.0, 6.0);
    assertThat(testUnit).isEqualTo(expectedResult);
  }

  @Test
  void testCase_getProduct() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 3).setValues(1, 1, 1, 2, 2, 2);
    final var matrix = Matrix.withRowCountAndColumnCount(3, 2).setValues(1, 1, 2, 2, 3, 3);

    // execute
    final var result = testUnit.getProduct(matrix);

    // verify
    final var expectedProduct = Matrix.withRowCountAndColumnCount(2, 2).setValues(6, 6, 12, 12);
    assertThat(result).isEqualTo(expectedProduct);
  }

  @Test
  void testCase_getRank_whenMatrixIsIdentityMatrix() {
    // define test parameters
    final var n = 10;

    // test loop
    for (var k = 1; k <= n; k++) {
      // setup
      final var testUnit = Matrix.createIdentityMatrixWithLength(k);

      // execute
      final var result = testUnit.getRank();

      // verify
      assertThat(result).isEqualTo(k);
    }
  }

  @Test
  void testCase_getSum() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 3).setValues(1.0, 1.0, 1.0, 2.0, 2.0, 2.0);
    final var matrix = Matrix.withRowCountAndColumnCount(2, 3).setValues(5.0, 5.0, 5.0, 6.0, 6, 6.0);

    // execute
    final var result = testUnit.getSum(matrix);

    // verify
    final var expectedResult = Matrix.withRowCountAndColumnCount(2, 3).setValues(6.0, 6.0, 6.0, 8.0, 8.0,
      8.0);
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_getTrace_whenMatrixIsIdentityMatrix() {
    // define test parameters
    final var n = 100;

    // test loop
    for (var k = 1; k <= n; k++) {
      // setup
      final var testUnit = Matrix.createIdentityMatrixWithLength(k);

      // execute
      final var result = testUnit.getTrace();

      // verify
      assertThat(result).isEqualTo(k);
    }
  }

  @Test
  void testCase_getTransposed_whenGivenMatrixIs4x3Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(4, 3).setValues(20.0, 10.0, 1.0, 10.0, 20.0, 1.0,
      20.0, 10.0, 1.0, 10.0, 20.0, 1.0);

    // execute
    final var result = testUnit.getTransposed();

    // verify
    final var expectedResult = Matrix.withRowCountAndColumnCount(3, 4).setValues(20.0, 10.0, 20.0, 10.0,
      10.0, 20.0, 10.0, 20.0, 1.0, 1.0, 1.0,
      1.0);
    assertThat(result).isEqualTo(expectedResult);
  }
}
