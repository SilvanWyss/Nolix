/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.object;

import java.math.BigDecimal;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonPositiveArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.SmallerArgumentException;
import ch.nolix.baseapi.validation.object.IBigDecimalMediator;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractBigDecimalMediator
extends AbstractObjectMediator<BigDecimal>
implements IBigDecimalMediator {
  /**
   * Creates a new {@link AbstractBigDecimalMediator} with the given argument.
   * 
   * @param argument
   */
  protected AbstractBigDecimalMediator(final BigDecimal argument) {
    super(argument);
  }

  /**
   * Creates a new {@link AbstractBigDecimalMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  protected AbstractBigDecimalMediator(final BigDecimal argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotNegative() {
    isNotNull();

    if (getStoredArgument().compareTo(BigDecimal.ZERO) < 0) {
      throw NegativeArgumentException.forArgumentAndArgumentName(getStoredArgument(), getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotSmallerThan(final BigDecimal value) {
    isNotNull();

    if (getStoredArgument().compareTo(value) < 0) {
      throw SmallerArgumentException.forArgumentAndArgumentNameAndLimit(getStoredArgument(), getArgumentName(), value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isPositive() {
    isNotNull();

    if (getStoredArgument().compareTo(BigDecimal.ZERO) <= 0) {
      throw NonPositiveArgumentException.forArgumentAndArgumentName(getStoredArgument(), getArgumentName());
    }
  }
}
