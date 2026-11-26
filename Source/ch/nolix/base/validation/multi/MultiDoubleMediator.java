/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.multi;

import ch.nolix.base.foundation.iterablemapper.SimpleIterableMapper;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonPositiveArgumentException;
import ch.nolix.baseapi.validation.multi.IMultiDoubleMediator;

/**
 * A {@link MultiDoubleMediator} is not mutable.
 * 
 * @author Silvan Wyss
 */
public final class MultiDoubleMediator extends AbstractMultiArgumentMediator<Double> implements IMultiDoubleMediator {
  private static final SimpleIterableMapper ITERABLE_MAPPER = new SimpleIterableMapper();

  /**
   * Creates a new {@link MultiDoubleMediator} for the given arguments.
   * 
   * @param arguments
   * @throws RuntimeException if the given arguments is null
   */
  private MultiDoubleMediator(final Iterable<Double> arguments) {
    super(arguments);
  }

  /**
   * @param arguments
   * @return a new {@link MultiDoubleMediator} for the given arguments
   * @throws RuntimeException if the given arguments is null
   */
  public static MultiDoubleMediator forArguments(final double[] arguments) {
    final var argumentsIterable = ITERABLE_MAPPER.toIterable(arguments);

    return new MultiDoubleMediator(argumentsIterable);
  }

  /**
   * @param arguments
   * @return a new {@link MultiDoubleMediator} for the given arguments
   * @throws RuntimeException if the given arguments is null
   */
  public static MultiDoubleMediator forArguments(final Iterable<Double> arguments) {
    return new MultiDoubleMediator(arguments);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void areBiggerThan(final double lowerBound) {
    var index = 1;

    for (final var a : getStoredArguments()) {
      if (a == null) {
        throw ArgumentIsNullException.forArgumentName(index + "th argument");
      }

      if (a <= lowerBound) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          a,
          index + "th argument",
          "is not bigger than " + lowerBound);
      }

      index++;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void arePositive() {
    var index = 1;

    for (final var a : getStoredArguments()) {
      if (a == null) {
        throw ArgumentIsNullException.forArgumentName(index + "th argument");
      }

      if (a <= 0) {
        throw NonPositiveArgumentException.forArgumentAndArgumentName(a, index + "th argument");
      }

      index++;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void areSmallerThan(final double upperBound) {
    var index = 1;

    for (final var a : getStoredArguments()) {
      if (a == null) {
        throw ArgumentIsNullException.forArgumentName(index + "th argument");
      }

      if (a >= upperBound) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          a,
          index + "th argument",
          "is not smaller than " + upperBound);
      }

      index++;
    }
  }
}
