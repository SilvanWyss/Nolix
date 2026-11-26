/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.math.algebra;

/**
 * @author Silvan Wyss
 */
public interface IVector {
  /**
   * @return the euclid norm of the current {@link IVector}
   */
  double getEuclidNorm();

  /**
   * @return the Manhattan norm of the current {@link IVector}
   */
  double getManhattanNorm();

  /**
   * @param factor
   * @return a new {@link IVector} that is the product of the current
   *         {@link IVector} with the given factor
   */
  IVector getProduct(double factor);

  /**
   * @return the size of the current {@link IVector}
   */
  int getSize();

  /**
   * @param vector
   * @return a new {@link IVector} that is the sum of the current {@link IVector}
   *         and the given vector
   */
  IVector getSum(IVector vector);

  /**
   * @param oneBasedIndex
   * @return the value of the current {@link IVector} at the given oneBasedIndex
   * @throws RuntimeException if the given oneBasedIndex is not positive or the
   *                          given oneBasedIndex is bigger than the size of the
   *                          current {@link IVector}
   */
  double getValueAtOneBasedIndex(int oneBasedIndex);

  /**
   * @param vector
   * @return true if the current {@link IVector} has the same size as the given
   *         vector, false otherwise
   */
  boolean hasSameSizeAs(IVector vector);

  /**
   * @return an array with the values of the current {@link IVector}
   */
  double[] toArray();
}
