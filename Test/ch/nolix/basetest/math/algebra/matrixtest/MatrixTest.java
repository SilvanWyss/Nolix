/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.matrixtest;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.algebra.Matrix;
import ch.nolix.base.math.algebra.Vector;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnrepresentingArgumentException;

/**
 * @author Silvan Wyss
 */
final class MatrixTest {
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
  void testCase_createIdentityMatrix_with10Rows() {
    // execute
    final var result = Matrix.createIdentityMatrixWithLength(10);

    // verify
    assertThat(result.getRowCount()).isEqualTo(10);
    assertThat(result.getColumnCount()).isEqualTo(10);
    for (var i = 1; i <= 10; i++) {
      for (var j = 1; j <= 10; j++) {
        if (i != j) {
          assertThat(result.getValue(i, j)).isEqualTo(0.0);
        } else {
          assertThat(result.getValue(i, j)).isEqualTo(1.0);
        }
      }
    }
  }

  @Test
  void testCase_createIdentityMatrix_with1Row() {
    // execute
    final var result = Matrix.createIdentityMatrixWithLength(1);

    // verify
    assertThat(result.getRowCount()).isEqualTo(1);
    assertThat(result.getColumnCount()).isEqualTo(1);
    assertThat(result.getValue(1, 1)).isEqualTo(1.0);
  }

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
  void testCase_getSolutionAsExtendedMatrix_whenMatrixIs2x3Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 3).setValues(4.0, 4.0, 30.0, 0.0, 2.0, 10.0);

    // execute
    final var result = testUnit.getSolutionAsExtendedMatrix();

    // verify
    assertThat(result.length).isEqualTo(2);
    assertThat(result[0]).isEqualTo(2.5);
    assertThat(result[1]).isEqualTo(5.0);
  }

  @Test
  void testCase_getSolutionAsExtendedMatrix_whenMatrixIs3x4Matrix() {
    // setup
    final var testUnit = //
    Matrix.withRowCountAndColumnCount(3, 4)
      .setValues(1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 1.0, 1.0);

    // execute
    final var result = testUnit.getSolutionAsExtendedMatrix();

    // verify
    assertThat(result.length).isEqualTo(3);
    assertThat(result[0]).isEqualTo(1.0);
    assertThat(result[1]).isEqualTo(1.0);
    assertThat(result[2]).isEqualTo(1.0);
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

  @Test
  void testCase_toPolynom_whenHas1Column() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(4, 1);
    testUnit.setValues(1.0, 2.0, 3.0, 4.0);

    // execute
    final var result = testUnit.toPolynom();

    // verify
    assertThat(result).hasStringRepresentation("x->x^3+2.0x^2+3.0x+4.0");
  }

  @Test
  void testCase_toPolynom_whenHas1Row() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(1, 4);
    testUnit.setValues(1.0, 2.0, 3.0, 4.0);

    // execute
    final var result = testUnit.toPolynom();

    // verify
    assertThat(result).hasStringRepresentation("x->x^3+2.0x^2+3.0x+4.0");
  }

  @Test
  void testCase_toPolynom_whenHas2Columns() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(4, 2);
    testUnit.setValues(1.0, 2.0, 3.0, 4.0, 11.0, 12.0, 13.0, 14.0);

    // execute & verify
    assertThatRunning(testUnit::toPolynom)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given Matrix '[1.0,2.0;3.0,4.0;11.0,12.0;13.0,14.0]' does not represent a Polynom.");
  }

  @Test
  void testCase_toPolynom_whenHas2Rows() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 4);
    testUnit.setValues(1.0, 2.0, 3.0, 4.0, 11.0, 12.0, 13.0, 14.0);

    // execute & verify
    assertThatRunning(testUnit::toPolynom)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given Matrix '[1.0,2.0,3.0,4.0;11.0,12.0,13.0,14.0]' does not represent a Polynom.");
  }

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
