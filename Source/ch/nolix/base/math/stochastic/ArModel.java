/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.math.stochastic;

import ch.nolix.base.math.algebra.Matrix;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.math.stochastic.IArModel;

/**
 * @author Silvan Wyss
 */
public final class ArModel extends AbstractStatisticalModel implements IArModel {
  private final double constant;

  private final double[] pCoefficients;

  /**
   * Creates a new {@link ArModel} with the given pOrder and inputValues.
   * 
   * @param pOrder
   * @param inputValues
   */
  private ArModel(final int pOrder, final double[] inputValues) {
    // Calls constructor of the base class.
    super(pOrder, inputValues);

    // Creates factor1 matrix.
    final var factor1Matrix = Matrix.withRowCountAndColumnCount(inputValues.length - pOrder, pOrder + 1);
    for (var i = 1; i <= factor1Matrix.getRowCount(); i++) {
      for (var j = 1; j < factor1Matrix.getColumnCount(); j++) {
        factor1Matrix.setValue(i, j, inputValues[i + factor1Matrix.getColumnCount() - j - 2]);
      }

      factor1Matrix.setValue(i, factor1Matrix.getColumnCount(), 1);
    }

    // Creates product matrix.
    final var productMatrix = Matrix.withRowCountAndColumnCount(inputValues.length - pOrder, 1);
    for (var i = pOrder; i < inputValues.length; i++) {
      productMatrix.setValue(i - pOrder + 1, 1, inputValues[i]);
    }

    // Calculates factor2 matrix.
    final var factor2Matrix = factor1Matrix.getMinimalFactorMatrix(productMatrix);

    // Sets p-coefficients.
    pCoefficients = new double[pOrder];
    for (var i = 0; i < pOrder; i++) {
      pCoefficients[i] = factor2Matrix.getValue(i + 1, 1);
    }

    // Sets constant.
    constant = factor2Matrix.getValue(factor2Matrix.getSize(), 1);
  }

  /**
   * @param pOrder
   * @param inputValues
   * @return a new {@link ArModel} with the given pOrder and inputValues
   */
  public static ArModel withOrderAndInputValues(final int pOrder, final double[] inputValues) {
    return new ArModel(pOrder, inputValues);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double getConstant() {
    return constant;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double getPCoefficient(final int index) {
    Validator.assertThat(index).thatIsNamed(LowerCaseVariableNameCatalog.INDEX).isBetween(1, getPOrder());

    return pCoefficients[index - 1];
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getPOrder() {
    return pCoefficients.length;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected double calculateNextValue() {
    var nextValue = constant;
    for (var i = 0; i < getPOrder(); i++) {
      nextValue += pCoefficients[i] * getValueFromBack(i + 1);
    }

    return nextValue;
  }
}
