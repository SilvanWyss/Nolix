/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.multi;

import ch.nolix.base.foundation.arrayiterableview.ArrayIterableView;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.validation.multi.IMultiStringMediator;

/**
 * A {@link MultiStringMediator} is not mutable.
 * 
 * @author Silvan Wyss
 */
public final class MultiStringMediator extends AbstractMultiArgumentMediator<String> implements IMultiStringMediator {
  /**
   * Creates a new {@link MultiStringMediator} for the given arguments.
   * 
   * @param arguments
   * @throws RuntimeException if the given arguments is null
   */
  private MultiStringMediator(final Iterable<String> arguments) {
    super(arguments);
  }

  /**
   * @param arguments
   * @return a new {@link MultiStringMediator} for the given arguments
   * @throws RuntimeException if the given arguments is null
   */
  public static MultiStringMediator forArguments(final Iterable<String> arguments) {
    return new MultiStringMediator(arguments);
  }

  /**
   * @param arguments
   * @return a new {@link MultiStringMediator} for the given arguments
   * @throws RuntimeException if the given arguments is null
   */
  public static MultiStringMediator forArguments(final String[] arguments) {
    final var argumentsIterableView = ArrayIterableView.forArray(arguments);

    return new MultiStringMediator(argumentsIterableView);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void areNotBlank() {
    var index = 1;

    for (final var a : getStoredArguments()) {
      if (a == null) {
        throw ArgumentIsNullException.forArgumentName(index + "th argument");
      }

      if (a.isBlank()) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(a, index + "th argument", "is blank");
      }

      index++;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void areNotEmpty() {
    var index = 1;

    for (final var a : getStoredArguments()) {
      if (a == null) {
        throw ArgumentIsNullException.forArgumentName(index + "th argument");
      }

      if (a.isEmpty()) {
        throw EmptyArgumentException.forArgumentAndArgumentName(a, "th argument");
      }

      index++;
    }
  }
}
