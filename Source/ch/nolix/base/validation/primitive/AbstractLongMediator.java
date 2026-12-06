/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.primitive;

import ch.nolix.base.validation.base.AbstractMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsInRangeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsOutOfRangeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.BiggerArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EqualArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidPortException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonNegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonPositiveArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.PositiveArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.SmallerArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PluralLowerCaseVariableNameCatalog;
import ch.nolix.baseapi.net.netcatalog.PortCatalog;
import ch.nolix.baseapi.validation.primitive.ILongMediator;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractLongMediator extends AbstractMediator implements ILongMediator {
  private final long argument;

  /**
   * Creates a new {@link AbstractLongMediator} for the given argument.
   * 
   * @param argument
   */
  protected AbstractLongMediator(final long argument) {
    this.argument = argument;
  }

  /**
   * Creates a new {@link AbstractLongMediator} for the given argumentName and
   * argument.
   * 
   * @param argumentName
   * @param argument
   * @throws RuntimeException if the given argumentName is null or blank
   */
  protected AbstractLongMediator(final String argumentName, final long argument) {
    super(argumentName);

    this.argument = argument;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isBetween(final int min, final int max) {
    isBetween((long) min, (long) max);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isBetween(final long min, final long max) {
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
  public final void isBiggerThan(final long value) {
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
  public final void isBiggerThanOrEquals(final long value) {
    if (argument < value) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        argument,
        getArgumentName(),
        "is not bigger than or equal to " + value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isEqualTo(final int value) {
    isEqualTo((long) value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isEqualTo(final long value) {
    if (argument != value) {
      throw UnequalArgumentException.forArgumentAndArgumentNameAndValue(argument, getArgumentName(), value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isEqualToAnyOf(final long... values) {
    if (values == null) {
      throw ArgumentIsNullException.forArgumentName(PluralLowerCaseVariableNameCatalog.VALUES);
    }

    for (final long v : values) {
      if (argument == v) {
        return;
      }
    }

    throw //
    InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
      argument,
      getArgumentName(),
      "does not equal one of the given values");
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
  public final void isNotBetween(final long min, final long max) {
    if (argument >= min && argument <= max) {
      throw ArgumentIsInRangeException.forArgumentNameAndArgumentAndRangeWithMinAndMax(
        getArgumentName(),
        argument,
        min,
        max);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotBiggerThan(final int value) {
    isNotBiggerThan((long) value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotBiggerThan(final long value) {
    if (argument > value) {
      throw BiggerArgumentException.forArgumentAndArgumentNameAndMax(argument, getArgumentName(), value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotEqualTo(final long value) {
    if (argument == value) {
      throw EqualArgumentException.forArgumentAndArgumentNameAndEqualValue(argument, getArgumentName(), value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotNegative() {
    if (argument < 0.0) {
      throw NegativeArgumentException.forArgumentAndArgumentName(argument, getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotPositive() {
    if (argument > 0) {
      throw PositiveArgumentException.forArgumentAndArgumentName(argument, getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotSmallerThan(final long min) {
    if (argument < min) {
      throw SmallerArgumentException.forArgumentAndArgumentNameAndMin(argument, getArgumentName(), min);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isPort() {
    if (argument < PortCatalog.MIN_PORT || argument > PortCatalog.MAX_PORT) {
      throw InvalidPortException.forPort(argument);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isPositive() {
    if (argument < 1) {
      throw NonPositiveArgumentException.forArgumentAndArgumentName(argument, getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isSmallerThan(final long value) {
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
  public final void isSmallerThanOrEquals(final long value) {
    if (argument > value) {
      throw BiggerArgumentException.forArgumentAndArgumentNameAndMax(argument, getArgumentName(), value);
    }
  }

  /**
   * @return the argument of the current {@link ILongMediator}
   */
  protected final long getArgument() {
    return argument;
  }
}
