/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.action;

import ch.nolix.base.errorcontrol.generalexception.GeneralException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.validation.action.IErrorMediator;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractErrorMediator implements IErrorMediator {
  private final Throwable optionalError;

  /**
   * Creates a new {@link AbstractErrorMediator} without exception.
   */
  protected AbstractErrorMediator() {
    optionalError = null;
  }

  /**
   * Creates a new {@link AbstractErrorMediator} for the given
   * exception.
   * 
   * @param exception
   * @throws RuntimeException if the given exception is null
   */
  protected AbstractErrorMediator(final Throwable exception) {
    // Asserts that the given exception is not null.
    if (exception == null) {
      throw ArgumentIsNullException.forArgumentType(Exception.class);
    }

    // Sets the exception of the current thrown exception mediator.
    this.optionalError = exception;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public final void withMessage() {
    // Handles the case that the current thrown exception mediator has an exception.
    if (optionalError != null && optionalError.getMessage() == null) {
      throw //
      GeneralException.withErrorMessage(
        "An exception with a message was expected,"
        + "but an exception without messag was received.");
    }
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public final void withMessage(final String message) {
    // Asserts that the given message is not null.
    if (message == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.MESSAGE);
    }

    // Handles the case that the current AbstractThrownExceptionMediator has an exception.
    if (optionalError != null) {
      // Asserts that the exception of the current AbstractThrownExceptionMediator has a
      // message.
      if (optionalError.getMessage() == null) {
        throw //
        GeneralException.withErrorMessage(
          "An exception with the message '"
          + message
          + "' was expected, but an exception without messag was received.");
      }

      // Asserts that the exception of the current AbstractThrownExceptionMediator has the
      // given message.
      if (!optionalError.getMessage().equals(message)) {
        throw //
        GeneralException.withErrorMessage(
          "An exception with the message '"
          + message
          + "' was expected, but an exception with the message '"
          + optionalError.getMessage()
          + "' was thrown.");
      }
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void withMessageThatMatches(final String regex) {
    if (regex == null) {
      throw ArgumentIsNullException.forArgumentName("regex");
    }

    final var message = optionalError.getMessage();

    if (message == null) {
      throw //
      GeneralException.withErrorMessage(
        "An exception with a message that matches the regex '"
        + regex
        + "' was expected, but an exception without message was thrown.");
    } else if (!message.matches(regex)) {
      throw //
      GeneralException.withErrorMessage(
        "An exception with a message that matches the regex '"
        + regex
        + "' was expected, but an exception with the message '"
        + message
        + "' was thrown.");
    } else {
      // Does nothing because there was not found any error.
    }
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public final void withoutMessage() {
    // Handles the case that the current AbstractThrownExceptionMediator has an exception.
    if (optionalError != null && optionalError.getMessage() != null) {
      throw //
      GeneralException.withErrorMessage(
        "An exception without message was expected, but an exception with the message '"
        + optionalError.getMessage()
        + "' was received.");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected final void finalize() throws Throwable {
    // Does nothing.
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * @return the exception of the current {@link AbstractErrorMediator}
   */
  protected final Throwable getException() {
    // Asserts that the current AbstractThrownExceptionMediator has an exception.
    if (optionalError == null) {
      throw //
      ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.EXCEPTION);
    }

    return optionalError;
  }

  /**
   * @return true if the current {@link AbstractErrorMediator} has an
   *         exception, false otherwise
   */
  protected final boolean hasException() {
    return optionalError != null;
  }
}
