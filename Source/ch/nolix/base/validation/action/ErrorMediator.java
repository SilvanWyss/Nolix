/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.action;

/**
 * A {@link ErrorMediator} is not mutable.
 * 
 * A {@link ErrorMediator} does not need to have an exception. In the
 * case an exception was expected, but not thrown, a
 * {@link ErrorMediator} must be created, but an exception cannot be
 * given to it.
 * 
 * @author Silvan Wyss
 */
public final class ErrorMediator extends AbstractErrorMediator {
  /**
   * Creates a new {@link ErrorMediator} without exception.
   */
  private ErrorMediator() {
    super();
  }

  /**
   * Creates a new {@link ErrorMediator} for the given exception.
   * 
   * @param exception
   * @throws RuntimeException if the given exception is null
   */
  private ErrorMediator(final Throwable exception) {
    // Calls constructor of the base class.
    super(exception);
  }

  /**
   * @param exception
   * @return a new {@link ErrorMediator} for the given exception
   * @throws RuntimeException if the given exception is null
   */
  public static ErrorMediator forException(final Throwable exception) {
    return new ErrorMediator(exception);
  }

  /**
   * @return a new {@link ErrorMediator} without exception
   */
  public static ErrorMediator withoutException() {
    return new ErrorMediator();
  }
}
