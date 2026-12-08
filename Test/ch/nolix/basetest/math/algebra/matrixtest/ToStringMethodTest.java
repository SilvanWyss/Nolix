/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.matrixtest;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.math.algebra.Matrix;

/**
 * @author Silvan Wyss
 */
final class ToStringMethodTest {
  @ParameterizedTest
  @CsvSource({
  "1, '[1.0]'",
  "2, '[1.0,0.0;0.0,1.0]'",
  "3, '[1.0,0.0,0.0;0.0,1.0,0.0;0.0,0.0,1.0]'",
  "4, '[1.0,0.0,0.0,0.0;0.0,1.0,0.0,0.0;0.0,0.0,1.0,0.0;0.0,0.0,0.0,1.0]'"
  })
  void testCase_toString_whenIsIdentityMatrix(final int size, final String expectedResult) {
    // setup
    final var testUnit = Matrix.createIdentityMatrixWithLength(size);

    // execute
    final var result = testUnit.toString();

    // execute
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_toString_whenMatrixIs1x1Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(1, 1);

    // execute
    final var result = testUnit.toString();

    // execute
    assertThat(result).isEqualTo("[0.0]");
  }

  @Test
  void testCase_toString_whenMatrixIs2x2Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(2, 2);

    // execute
    final var result = testUnit.toString();

    // execute
    assertThat(result).isEqualTo("[0.0,0.0;0.0,0.0]");
  }

  @Test
  void testCase_toString_whenMatrixIs3x3Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(3, 3);

    // execute
    final var result = testUnit.toString();

    // execute
    assertThat(result).isEqualTo("[0.0,0.0,0.0;0.0,0.0,0.0;0.0,0.0,0.0]");
  }

  @Test
  void testCase_toString_whenMatrixIs4x4Matrix() {
    // setup
    final var testUnit = Matrix.withRowCountAndColumnCount(4, 4);

    // execute
    final var result = testUnit.toString();

    // execute
    assertThat(result).isEqualTo("[0.0,0.0,0.0,0.0;0.0,0.0,0.0,0.0;0.0,0.0,0.0,0.0;0.0,0.0,0.0,0.0]");
  }
}
