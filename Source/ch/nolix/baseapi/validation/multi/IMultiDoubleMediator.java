/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.multi;

/**
 * @author Silvan Wyss
 */
public interface IMultiDoubleMediator {
  /**
   * @param lowerBound
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link IMultiDoubleMediator} is null or not bigger
   *                          than the given lowerBound
   */
  void areBiggerThan(double lowerBound);

  /**
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link IMultiDoubleMediator} is null or not positive
   */
  void arePositive();

  /**
   * @param upperBound
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link IMultiDoubleMediator} is null or not bigger
   *                          than the given upperBound
   */
  void areSmallerThan(double upperBound);
}
