/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.math.algebra;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;

/**
 * @author Silvan Wyss
 */
public interface IMatrix { // NOSONAR: A IMatrix is a principal object thus it has many methods.
  /**
   * Adds the given matrix to the current {@link IMatrix}.
   * 
   * @param matrix
   * @return the current {@link IMatrix}
   * @throws UnequalArgumentException if the given matrix has not as many rows as
   *                                  the current {@link IMatrix}
   * @throws UnequalArgumentException if the given matrix has not as many columns
   *                                  as the current {@link IMatrix}
   */
  IMatrix add(IMatrix matrix);

  /**
   * Appends a new row with the given row values at the bottom of the current
   * {@link IMatrix}.
   * 
   * @param rowValues
   * @return the current {@link IMatrix}
   * @throws RuntimeException if not as many row values are given than the number
   *                          of columns of the current {@link IMatrix}
   */
  IMatrix appendAtBottom(double... rowValues);

  /**
   * Appends the given matrix at the right of the current {@link IMatrix}.
   * 
   * @param matrix
   * @return the current {@link IMatrix}
   * @throws UnequalArgumentException if the given matrix has not as many rows as
   *                                  the current {@link IMatrix}
   */
  IMatrix appendAtRight(IMatrix matrix);

  /**
   * @return a clone of the current {@link IMatrix}
   */
  IMatrix getClone();

  /**
   * @return the number of columns of the current {@link IMatrix}
   */
  int getColumnCount();

  /**
   * @return the column vectors of the current {@link IMatrix}
   */
  IVector[] getColumnVectors();

  /**
   * @return the inverse matrix of the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} is not regular
   */
  IMatrix getInverse();

  /**
   * @param columnCount
   * @return a matrix with the first columns of the current {@link IMatrix}
   * @throws RuntimeException if the given column count is not valid
   */
  IMatrix getMatrixWithFirstColumns(int columnCount);

  /**
   * @param columnCount
   * @return a matrix with the last columns of the current {@link IMatrix}
   * @throws RuntimeException if the given column count is not valid
   */
  IMatrix getMatrixWithLastColumns(int columnCount);

  /**
   * This method implements the least squares algorithm.
   * 
   * @param solutionMatrix
   * @return a matrix A so that the matrix X*A-Y is minimal. -X is the current
   *         {@link IMatrix}. -Y is the given solution matrix. The following
   *         formula is used: A = (X_t*X)^-1*X_t*Y
   * @throws UnequalArgumentException if the given solution matrix has not 1
   *                                  column
   * @throws UnequalArgumentException if the given solution matrix has not as many
   *                                  rows as the current {@link IMatrix}
   */
  IMatrix getMinimalFactorMatrix(IMatrix solutionMatrix);

  /**
   * @param matrix
   * @return the product of the current {@link IMatrix} and the given matrix
   * @throws UnequalArgumentException if the given matrix has not as many rows as
   *                                  the current {@link IMatrix} columns has
   */
  IMatrix getProduct(IMatrix matrix);

  /**
   * @return a pseudo inverse matrix of the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} is not quadratic
   */
  IMatrix getPseudoInverse();

  /**
   * @return the rank of the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} is not quadratic
   */
  int getRank();

  /**
   * @return the number of rows of the current {@link IMatrix}
   */
  int getRowCount();

  /**
   * @return the row vectors of the current {@link IMatrix}
   */
  IVector[] getRowVectors();

  /**
   * @return the size of the current {@link IMatrix}
   */
  int getSize();

  /**
   * @return the solution when the current {@link IMatrix} is an extended matrix
   *         of a linear equation system
   */
  double[] getSolutionAsExtendedMatrix();

  /**
   * @param matrix
   * @return the matrix that is the sum of the current {@link IMatrix} and the
   *         given matrix
   * @throws UnequalArgumentException if the given matrix has not the same size as
   *                                  the current {@link IMatrix}
   */
  IMatrix getSum(IMatrix matrix);

  /**
   * @return the trace of the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} is not quadratic
   */
  double getTrace();

  /**
   * @return the transposed matrix of the current {@link IMatrix}
   */
  IMatrix getTransposed();

  /**
   * @param rowIndex
   * @param columnIndex
   * @return the value in the row with the given row index and the column with the
   *         given column index
   * @throws RuntimeException if the current {@link IMatrix} does not contain a
   *                          row with the given row index
   * @throws RuntimeException if the current {@link IMatrix} does not contain a
   *                          column with the given column index
   */
  double getValue(int rowIndex, int columnIndex);

  /**
   * @param matrix
   * @return true if the current {@link IMatrix} has the same size as the given
   *         matrix, false otherwise
   */
  boolean hasSameSize(IMatrix matrix);

  /**
   * @return true if the current {@link IMatrix} is an identity matrix, false
   *         otherwise
   */
  boolean isIdentityMatrix();

  /**
   * @return true if the current {@link IMatrix} is a quadratic matrix, false
   *         otherwise
   */
  boolean isQuadratic();

  /**
   * @return true if the current {@link IMatrix} is regular, false otherwise
   */
  boolean isRegular();

  /**
   * Multiplies the current {@link IMatrix} with the given factor.
   * 
   * @param factor
   * @return the current {@link IMatrix}
   */
  IMatrix multiply(double factor);

  /**
   * Multiplies the row with the given row index with the given factor.
   * 
   * @param rowIndex
   * @param factor
   * @return the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} does not contain a
   *                          row with the given row index
   */
  IMatrix multiplyRow(int rowIndex, double factor);

  /**
   * Removes the zero rows of the current {@link IMatrix} using an epsilon
   * 
   * @return the current {@link IMatrix}
   */
  IMatrix removeZeroRows();

  /**
   * Sets the values of the current {@link IMatrix} to the given value.
   * 
   * @param value
   * @return the current {@link IMatrix}
   */
  IMatrix setAllValuesTo(double value);

  /**
   * Sets the diagonal values of the current {@link IMatrix} to the given value.
   * 
   * @param value
   * @return the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} is not quadratic
   */
  IMatrix setDiagonalValuesTo(double value);

  /**
   * Sets the value in the row with the given row index and the column with the
   * given column index.
   * 
   * @param rowIndex
   * @param columnIndex
   * @param value
   * @return the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} does not contain a
   *                          row with the given row index
   * @throws RuntimeException if the current {@link IMatrix} does not contain a
   *                          column with the given column index
   */
  IMatrix setValue(int rowIndex, int columnIndex, double value);

  /**
   * Sets the values of the current {@link IMatrix}.
   * 
   * @param values
   * @return the current {@link IMatrix}
   * @throws RuntimeException if not as many values are given as the current
   *                          {@link IMatrix} contains
   */
  IMatrix setValues(double... values);

  /**
   * Swaps the rows with the given indexes.
   * 
   * @param row1Index
   * @param row2Index
   * @return the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} does not have a row
   *                          with the given row1 index
   * @throws RuntimeException if the current {@link IMatrix} does not have a row
   *                          with the given row1 index
   */
  IMatrix swapRows(int row1Index, int row2Index);

  /**
   * @return a polynom representation of the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} does not represent a
   *                          {@link IPolynom}
   */
  IPolynom toPolynom();

  /**
   * @return a vector representation of the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} does not represent a
   *                          {@link IVector}
   */
  IVector toVector();

  /**
   * Transforms the first part of the current {@link IMatrix} to an identity
   * matrix.
   * 
   * @return the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} has more rows than
   *                          columns
   * @throws RuntimeException if the current {@link IMatrix} has linear depending
   *                          rows
   */
  IMatrix transformFirstPartToIdentityMatrix();

  /**
   * Transforms the current {@link IMatrix} to an equivalent upper left matrix.
   * 
   * @return the current {@link IMatrix}
   */
  IMatrix transformToEquivalentUpperLeftMatrix();

  /**
   * Transposes the current {@link IMatrix}.
   * 
   * @return the current {@link IMatrix}
   */
  IMatrix transpose();
}
