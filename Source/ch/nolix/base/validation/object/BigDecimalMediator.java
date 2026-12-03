/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.object;

import java.math.BigDecimal;

/**
 * @author Silvan Wyss
 */
public final class BigDecimalMediator extends AbstractBigDecimalMediator {
  /**
   * Creates a new {@link BigDecimalMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  private BigDecimalMediator(final BigDecimal argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * @param argument
   * @param argumentName
   * @return a new {@link BigDecimalMediator} for the given argument with the
   *         given argumentName
   */
  public static BigDecimalMediator forArgumentAndArgumentName(final BigDecimal argument, final String argumentName) {
    return new BigDecimalMediator(argument, argumentName);
  }
}
