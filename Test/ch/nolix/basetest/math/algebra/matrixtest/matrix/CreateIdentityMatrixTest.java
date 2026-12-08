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
final class CreateIdentityMatrixTest {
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
}
