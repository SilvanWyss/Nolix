/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.math.algebra;

import ch.nolix.base.commontype.doubletool.DoubleTool;
import ch.nolix.base.foundation.math.NumberComparator;
import ch.nolix.base.math.basic.BasicCalculator;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.math.algebra.IPolynom;
import ch.nolix.baseapi.math.algebra.IVector;

/**
 * A {@link Polynom} is not mutable.
 * 
 * A {@link Polynom} stores its coefficients in an array from the highest to the
 * lowest coefficient.
 * 
 * -degree: n
 * 
 * -array: [a_n,…,a_0]
 * 
 * @author Silvan Wyss
 */
public final class Polynom implements IPolynom {
  public static final Polynom ZERO_POLYNOM = new Polynom();

  public static final String DEFAULT_PARAMETER_SYMBOL = "x";

  private static final BasicCalculator BASIC_CALCULATOR = new BasicCalculator();

  private static final DoubleTool DOUBLE_TOOL = new DoubleTool();

  private final double[] coefficients;

  private Polynom optionalDerivedPolynom;

  /**
   * Creates a new zero {@link Polynom}.
   */
  private Polynom() {
    coefficients = new double[0];
  }

  /**
   * Creates a new {@link Polynom} with the given coefficientArray.
   * 
   * @param coefficientArray
   * @throws RuntimeException if the given coefficients is null
   * @throws RuntimeException if the highest of the given coefficients is 0.0
   */
  private Polynom(final double[] coefficientArray) {
    // Asserts that the given coefficientArray is not null.
    Validator.assertThat(coefficientArray).thatIsNamed("coefficient array").isNotNull();

    // Handles the case that the given coefficient array is not empty.
    if (coefficientArray.length > 0) {
      // Asserts that the given highest coefficient is not 0.0.
      Validator.assertThat(coefficientArray[0]).thatIsNamed("highest coefficient").isNotEqualTo(0.0);
    }

    // Sets the coefficients of the current Polynom.
    coefficients = coefficientArray; // NOSONAR: A Polynom operates on the original instance.
  }

  /**
   * @param coefficients
   * @return a new {@link Polynom} with the given coefficients
   */
  public static Polynom withCoefficients(final double... coefficients) {
    return new Polynom(coefficients);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean equals(final Object object) {
    return object instanceof final Polynom polynom && equals(polynom);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double getCoefficientForDegree(final int degree) {
    // Asserts that the given degree is between 0 and the degree of the current
    // Polynom.
    Validator.assertThat(degree).thatIsNamed(LowerCaseVariableNameCatalog.DEGREE).isBetween(0, getDegree());

    return coefficients[coefficients.length - degree - 1];
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getDegree() {
    return coefficients.length - 1;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IPolynom getDerived() {
    return getDerived(1);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IPolynom getDerived(final int deriveCount) {
    if (deriveCount == 1) {
      if (optionalDerivedPolynom == null) {
        optionalDerivedPolynom = calculateDerived(1);
      }

      return optionalDerivedPolynom;
    }

    return calculateDerived(deriveCount);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IPolynom getIntegrated() {
    return getIntegrated(1);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IPolynom getIntegrated(final int integrationCount) {
    Validator.assertThat(integrationCount).thatIsNamed("integration count").isNotNegative();

    final var degree = getDegree();
    final var integratedDegree = degree + integrationCount;

    final var integratedCoefficients = new double[integratedDegree + 1];
    for (var i = 0; i < integratedDegree; i++) {
      if (NumberComparator.isZero(coefficients[i])) {
        integratedCoefficients[i] = 0.0;
      } else {
        var integratedCoefficient = coefficients[i];

        for (var j = degree - i + 1; j < integratedDegree - i + 1; j++) {
          integratedCoefficient /= j;
        }

        integratedCoefficients[i] = integratedCoefficient;
      }
    }

    return new Polynom(integratedCoefficients);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double getSlopeAt(final double x) {
    return getDerived().getValueAt(x);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double getValueAt(final double x) {
    if (isZeroPolynom()) {
      return 0.0;
    }

    return getValueAtWhenIsNotZeroPolynom(x);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int hashCode() {
    return toString().hashCode();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasSameDegreeAs(final IPolynom polynom) {
    return polynom != null && getDegree() == polynom.getDegree();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isZeroPolynom() {
    return coefficients.length == 0;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double[] toArray() {
    return coefficients.clone();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    return toString(DEFAULT_PARAMETER_SYMBOL);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toString(final String parameterSymbol) {
    Validator.assertThat(parameterSymbol).thatIsNamed("parameter symbol").isNotBlank();

    final var stringBuilder = new StringBuilder();

    stringBuilder.append(parameterSymbol + "->");
    appendHigherCoefficientsTo(stringBuilder, parameterSymbol);
    appendLinearCoefficientTo(stringBuilder, parameterSymbol);
    appendConstantTo(stringBuilder);

    return stringBuilder.toString();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IVector toVector() {
    return Vector.withValues(coefficients);
  }

  /**
   * Appends the constant of the current {@link Polynom} to the given
   * stringBuilder.
   * 
   * @param stringBuilder
   */
  private void appendConstantTo(final StringBuilder stringBuilder) {
    if (coefficients.length == 0) {
      stringBuilder.append("0.0");
    } else {
      final var constant = coefficients[coefficients.length - 1];

      if (!NumberComparator.isZero(constant)) {
        if (coefficients.length > 1 && constant > 0.0) {
          stringBuilder.append("+");
        }

        stringBuilder.append(DOUBLE_TOOL.toString(constant));
      }
    }
  }

  /**
   * Appends the higher coefficients of the current {@link Polynom} with the given
   * parameterSymbol to the given stringBuilder.
   * 
   * @param stringBuilder
   * @param parameterSymbol
   */
  private void appendHigherCoefficientsTo(final StringBuilder stringBuilder, final String parameterSymbol) {
    final var degree = getDegree();

    for (var i = 0; i < degree - 1; i++) {
      final var coefficient = coefficients[i];

      if (!NumberComparator.isZero(coefficient)) {
        if (i > 0 && coefficient > 0.0) {
          stringBuilder.append('+');
        }

        if (!NumberComparator.isOne(coefficient)) {
          stringBuilder.append(DOUBLE_TOOL.toString(coefficient));
        }

        final var coefficientDegree = degree - i;
        stringBuilder.append(parameterSymbol).append("^").append(coefficientDegree);
      }
    }
  }

  /**
   * Appends the linear coefficient of the current {@link Polynom} with the given
   * parameterSymbol to the given stringBuilder.
   * 
   * @param stringBuilder
   * @param parameterSymbol
   */
  private void appendLinearCoefficientTo(final StringBuilder stringBuilder, final String parameterSymbol) {
    if (coefficients.length > 1) {
      final var linearCoefficient = coefficients[coefficients.length - 2];

      if (!NumberComparator.isZero(linearCoefficient)) {
        if (coefficients.length > 2 && linearCoefficient > 0.0) {
          stringBuilder.append("+");
        }

        stringBuilder.append(DOUBLE_TOOL.toString(linearCoefficient) + parameterSymbol);
      }
    }
  }

  /**
   * @param deriveCount
   * @return a new {@link Polynom} that is derived from the current
   *         {@link Polynom} as many times as the given deriveCount says
   * @throws RuntimeException if the given deriveCount is negative
   */
  private Polynom calculateDerived(final int deriveCount) {
    Validator.assertThat(deriveCount).thatIsNamed("derive count").isNotNegative();

    if (deriveCount == 0) {
      return this;
    }

    final var degree = getDegree();
    final var derivedDegree = BASIC_CALCULATOR.getMax(0, degree - deriveCount);
    final var derivedCoefficients = new double[derivedDegree + 1];

    for (var derivedCoefficientIndex = 0; derivedCoefficientIndex <= derivedDegree; derivedCoefficientIndex++) {
      var derivedCoefficient = coefficients[derivedCoefficientIndex];

      for (var j = degree - derivedCoefficientIndex; j > derivedDegree - derivedCoefficientIndex; j--) {
        derivedCoefficient *= j;
      }

      derivedCoefficients[derivedCoefficientIndex] = derivedCoefficient;
    }

    return new Polynom(derivedCoefficients);
  }

  /**
   * @param polynom
   * @return true if the current {@link Polynom} equals the given polynom, false
   *         otherwise
   */
  private boolean equals(final Polynom polynom) {
    if (!hasSameDegreeAs(polynom)) {
      return false;
    }

    for (var i = 0; i < coefficients.length; i++) {
      if (!NumberComparator.areEqual(coefficients[i], polynom.coefficients[i])) {
        return false;
      }
    }

    return true;
  }

  /**
   * @param x
   * @return the value of the current {@link Polynom} at the given x for the case
   *         that the current {@link Polynom} is not a zero polynom
   */
  private double getValueAtWhenIsNotZeroPolynom(final double x) {
    var value = coefficients[0];

    var base = 1.0;
    for (var i = 1; i < coefficients.length; i++) {
      base *= x;
      value += coefficients[i] * base;
    }

    return value;
  }
}
