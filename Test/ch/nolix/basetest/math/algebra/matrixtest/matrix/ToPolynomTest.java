/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.matrixtest.matrix;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.algebra.Matrix;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnrepresentingArgumentException;

/**
 * @author Silvan Wyss
 */
final class ToPolynomTest {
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
}
