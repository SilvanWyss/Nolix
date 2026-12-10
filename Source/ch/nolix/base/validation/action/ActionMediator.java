/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.action;

import ch.nolix.baseapi.errorcontrol.generalexception.GeneralException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.validation.action.IActionMediator;
import ch.nolix.baseapi.validation.action.IErrorWithOfTypeMethodMediator;

/**
 * A {@link ActionMediator} is not mutable.
 * 
 * @author Silvan Wyss
 */
public final class ActionMediator implements IActionMediator {
  private final Runnable closure;

  /**
   * Creates a new {@link ActionMediator} for the given closure.
   * 
   * @param closure
   * @throws RuntimeException if the given closure is null
   */
  private ActionMediator(final Runnable closure) {
    // Asserts that the given closure is not null.
    if (closure == null) {
      throw ArgumentIsNullException.forArgumentName("closure");
    }

    // Sets the closure of the current ClosureMediator.
    this.closure = closure;
  }

  /**
   * @param closure
   * @return a new {@link ActionMediator} for the given closure
   * @throws RuntimeException if the given closure is null
   */
  public static ActionMediator forClosure(final Runnable closure) {
    return new ActionMediator(closure);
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
  public IErrorWithOfTypeMethodMediator throwsException() {
    try {
      closure.run();
      throw GeneralException.withErrorMessage("An exception was expected, but no exception was thrown.");
    } catch (final Throwable exception) { // NOSONAR: All errors must be caught.
      return ErrorWithOfTypeMethodMediator.forException(exception);
    }
  }
}
