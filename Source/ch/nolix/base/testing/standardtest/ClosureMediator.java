/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.testing.standardtest;

import ch.nolix.base.errorcontrol.generalexception.GeneralException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.testing.standardtest.IClosureMediator;
import ch.nolix.baseapi.testing.standardtest.IExtendedThrownExceptionMediator;

/**
 * A {@link ClosureMediator} is not mutable.
 * 
 * @author Silvan Wyss
 */
public final class ClosureMediator implements IClosureMediator {
  private final Runnable closure;

  /**
   * Creates a new {@link ClosureMediator} for the given closure.
   * 
   * @param closure
   * @throws RuntimeException if the given closure is null
   */
  private ClosureMediator(final Runnable closure) {
    // Asserts that the given closure is not null.
    if (closure == null) {
      throw ArgumentIsNullException.forArgumentName("closure");
    }

    // Sets the closure of the current ClosureMediator.
    this.closure = closure;
  }

  /**
   * @param closure
   * @return a new {@link ClosureMediator} for the given closure
   * @throws RuntimeException if the given closure is null
   */
  public static ClosureMediator forClosure(final Runnable closure) {
    return new ClosureMediator(closure);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void doesNotThrowException() {
    try {
      closure.run();
    } catch (final Throwable exception) { // NOSONAR: All errors must be caught.

      final var message = exception.getMessage();

      if (message == null || message.isBlank()) {
        throw //
        GeneralException.withErrorMessage(
          "An exception was not expected, but a "
          + exception.getClass().getName()
          + " was thrown.");
      }

      throw //
      GeneralException.withErrorMessage(
        "An exception was not expected, but a "
        + exception.getClass().getName()
        + " was thrown with the message '"
        + message
        + "'");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IExtendedThrownExceptionMediator throwsException() {
    try {
      closure.run();
      throw GeneralException.withErrorMessage("An exception was expected, but no exception was thrown.");
    } catch (final Throwable exception) { // NOSONAR: All errors must be caught.
      return ExtendedThrownExceptionMediator.forExcetpion(exception);
    }
  }
}
