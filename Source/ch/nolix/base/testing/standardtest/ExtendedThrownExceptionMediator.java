/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.testing.standardtest;

import ch.nolix.base.errorcontrol.generalexception.GeneralException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.testing.standardtest.IExtendedThrownExceptionMediator;
import ch.nolix.baseapi.testing.standardtest.IThrownExceptionMediator;

/**
 * A {@link ExtendedThrownExceptionMediator} is not mutable.
 * 
 * @author Silvan Wyss
 */
public final class ExtendedThrownExceptionMediator extends AbstractThrownExceptionMediator
implements IExtendedThrownExceptionMediator {
  /**
   * Creates a new {@link ExtendedThrownExceptionMediator} for the given
   * exception.
   * 
   * @param exception
   * @throws RuntimeException if the given exception is null
   */
  private ExtendedThrownExceptionMediator(final Throwable exception) {
    // Calls constructor of the base class.
    super(exception);
  }

  /**
   * @param exception
   * @return a new {@link ExtendedThrownExceptionMediator} for the given exception
   * @throws RuntimeException if the given exception is null
   */
  public static ExtendedThrownExceptionMediator forException(final Throwable exception) {
    return new ExtendedThrownExceptionMediator(exception);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <E extends Exception> IThrownExceptionMediator ofType(final Class<E> type) {
    // Asserts that the given type is not null.
    if (type == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.TYPE);
    }

    // Handles the case that the current extended thrown exception mediator
    // does not have an exception.
    if (!hasException()) {
      return ThrownExceptionMediator.withoutException();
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

    return ThrownExceptionMediator.forException(getException());
  }
}
