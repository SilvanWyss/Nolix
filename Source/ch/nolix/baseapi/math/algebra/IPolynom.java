/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.math.algebra;

/**
 * @author Silvan Wyss
 */
public interface IPolynom {
  /**
   * @param degree
   * @return the coefficient for the given degree from the current
   *         {@link IPolynom}
   * @throws RuntimeException if the given degree is not between 0 and the degree
   *                          of the current {@link IPolynom}
   */
  double getCoefficientForDegree(int degree);

  /**
   * @return the degree of the current {@link IPolynom}
   */
  int getDegree();

  /**
   * @return a new {@link IPolynom} that is derived from the current
   *         {@link IPolynom}
   */
  IPolynom getDerived();

  /**
   * @param deriveCount
   * @return a new {@link IPolynom} that is derived from the current
   *         {@link IPolynom} as many times as the given deriveCount says
   * @throws RuntimeException if the given deriveCount is negative
   */
  IPolynom getDerived(int deriveCount);

  /**
   * @return a new {@link IPolynom} that is the integration of the current
   *         {@link IPolynom}
   */
  IPolynom getIntegrated();

  /**
   * @param integrationCount
   * @return a new {@link IPolynom} that is the integration from the current
   *         {@link IPolynom} as many times as the given integrationCount says
   * @throws RuntimeException if the given integrationCount is negative
   */
  IPolynom getIntegrated(int integrationCount);

  /**
   * @param x
   * @return the slope of the current {@link IPolynom} at the given x
   */
  double getSlopeAt(double x);

  /**
   * This method implements the Horner scheme to calculate the value.
   * 
   * @param x
   * @return the value of the current {@link IPolynom} at the given x
   */
  double getValueAt(double x);

  /**
   * @param polynom
   * @return true if the current {@link IPolynom} has the same degree as the given
   *         polynom, false otherwise
   */
  boolean hasSameDegreeAs(IPolynom polynom);

  /**
   * A {@link IPolynom} is a zero {@link IPolynom} if all its coefficients are
   * 0.0.
   * 
   * @return true if the current {@link IPolynom} is a zero {@link IPolynom},
   *         false otherwise
   */
  boolean isZeroPolynom();

  /**
   * @return a new array with the coefficients of the current {@link IPolynom}
   */
  double[] toArray();

  /**
   * @param parameterSymbol
   * @return a {@link String} representation of the current {@link IPolynom} with
   *         the given parameterSymbol
   * @throws RuntimeException if the given parameterSymbol is null
   */
  String toString(String parameterSymbol);

  /**
   * @return a new {@link IVector} with the coefficients of the current
   *         {@link IPolynom}
   */
  IVector toVector();
}
