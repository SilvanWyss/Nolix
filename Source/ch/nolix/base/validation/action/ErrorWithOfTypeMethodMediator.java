/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.action;

import ch.nolix.base.errorcontrol.generalexception.GeneralException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.validation.action.IErrorMediator;
import ch.nolix.baseapi.validation.action.IErrorWithOfTypeMethodMediator;

/**
 * A {@link ErrorWithOfTypeMethodMediator} is not mutable.
 * 
 * @author Silvan Wyss
 */
public final class ErrorWithOfTypeMethodMediator extends AbstractErrorMediator
implements IErrorWithOfTypeMethodMediator {
  /**
   * Creates a new {@link ErrorWithOfTypeMethodMediator} for the given
   * exception.
   * 
   * @param exception
   * @throws RuntimeException if the given exception is null
   */
  private ErrorWithOfTypeMethodMediator(final Throwable exception) {
    // Calls constructor of the base class.
    super(exception);
  }

  /**
   * @param exception
   * @return a new {@link ErrorWithOfTypeMethodMediator} for the given exception
   * @throws RuntimeException if the given exception is null
   */
  public static ErrorWithOfTypeMethodMediator forException(final Throwable exception) {
    return new ErrorWithOfTypeMethodMediator(exception);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <E extends Exception> IErrorMediator ofType(final Class<E> type) {
    // Asserts that the given type is not null.
    if (type == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.TYPE);
    }

    // Handles the case that the current extended thrown exception mediator
    // does not have an exception.
    if (!hasException()) {
      return ErrorMediator.withoutException();
    }

    // Handles the case that the current extended thrown exception mediator has an
    // exception.
    if (!type.isAssignableFrom(getException().getClass())) {
      throw GeneralException.withErrorMessage(
        "An exception of the type "
        + type.getName()
        + " was expected, but an exception of the type "
        + getException().getClass().getName()
        + " was thrown.");
    }

    return ErrorMediator.forException(getException());
  }
}
