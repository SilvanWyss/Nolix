/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.primitive;

import ch.nolix.base.foundation.math.NumberComparator;
import ch.nolix.base.validation.base.AbstractMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsOutOfRangeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.BiggerArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EqualArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonNegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonPositiveArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.SmallerArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;
import ch.nolix.baseapi.validation.primitive.IDoubleMediator;
import ch.nolix.baseapi.validation.primitive.IDoubleDeviationMediator;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractDoubleMediator extends AbstractMediator implements IDoubleMediator {
  private final double argument;

  /**
   * Creates a new {@link AbstractDoubleMediator} for the given argument.
   * 
   * @param argument
   */
  protected AbstractDoubleMediator(final double argument) {
    this.argument = argument;
  }

  /**
   * Creates a new {@link AbstractDoubleMediator} for the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   * @throws RuntimeException if the given argumentName is null or blank
   */
  protected AbstractDoubleMediator(final double argument, final String argumentName) {
    super(argumentName);

    this.argument = argument;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isBetween(final double min, final double max) {
    if (argument < min || argument > max) {
      throw //
      ArgumentIsOutOfRangeException.forArgumentAndArgumentNameAndRangeWithMinAndMax(
        argument,
        getArgumentName(),
        min,
        max);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isBiggerThan(final double value) {
    if (argument <= value) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        argument,
        getArgumentName(),
        "is not bigger than " + value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isEqualTo(final double value) {
    if (!NumberComparator.areEqual(argument, value)) {
      throw UnequalArgumentException.forArgumentAndArgumentNameAndValue(argument, getArgumentName(), value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNegative() {
    if (argument >= 0) {
      throw NonNegativeArgumentException.forArgumentAndArgumentName(argument, getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotBiggerThan(final double value) {
    if (argument > value) {
      throw BiggerArgumentException.forArgumentAndArgumentNameAndMax(argument, getArgumentName(), value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotEqualTo(final double value) {
    if (NumberComparator.areEqual(argument, value)) {
      throw EqualArgumentException.forArgumentAndArgumentNameAndEqualValue(argument, getArgumentName(), value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotNegative() {
    if (argument < 0) {
      throw NegativeArgumentException.forArgumentAndArgumentName(argument, getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotPositive() {
    if (argument <= 0) {
      throw NonPositiveArgumentException.forArgumentAndArgumentName(argument, getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotSmallerThan(final double min) {
    if (argument < min) {
      throw SmallerArgumentException.forArgumentAndArgumentNameAndMin(argument, getArgumentName(), min);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isPositive() {
    if (argument <= 0) {
      throw NonPositiveArgumentException.forArgumentAndArgumentName(argument, getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isSmallerThan(final double value) {
    if (argument >= value) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        argument,
        getArgumentName(),
        "is not smaller than " + value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final IDoubleDeviationMediator withMaxDeviation(final double maxDeviation) {
    return //
    DoubleDeviationMediator.forArgumentAndArgumentNameAndMaxDeviation(getArgument(), getArgumentName(), maxDeviation);
  }

  /**
   * @return the argument of this double mediator
   */
  protected final double getArgument() {
    return argument;
  }
}
