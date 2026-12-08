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
final class GetSolutionAsExtendedMatrixTest {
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
}
