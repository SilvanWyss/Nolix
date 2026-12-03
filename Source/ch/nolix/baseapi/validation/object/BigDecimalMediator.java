/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.object;

import java.math.BigDecimal;

/**
 * @author Silvan Wyss
 */
public interface BigDecimalMediator extends ObjectMediator<BigDecimal> {
  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link BigDecimalMediator} is null or
   *                          negative
   */
  void isNotNegative();

  /**
   * @param value
   * @throws RuntimeException if the argument of the current
   *                          {@link BigDecimalMediator} is null or
   *                          smaller than the given value
   */
  void isNotSmallerThan(BigDecimal value);

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link BigDecimalMediator} is null or not
   *                          positive
   */
  void isPositive();
}
