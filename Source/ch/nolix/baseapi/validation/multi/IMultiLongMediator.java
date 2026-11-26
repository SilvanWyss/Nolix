/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.multi;

/**
 * @author Silvan Wyss
 */
public interface IMultiLongMediator {
  /**
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link IMultiLongMediator} is null or negative
   */
  void areNotNegative();

  /**
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link IMultiLongMediator} is null or not positive
   */
  void arePositive();
}
