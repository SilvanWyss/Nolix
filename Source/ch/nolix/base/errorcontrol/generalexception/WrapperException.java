/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.errorcontrol.generalexception;

@SuppressWarnings("serial")
public final class WrapperException extends RuntimeException {
  public static final String DEFAULT_ERROR_MESSAGE = "An error occurred.";

  /**
   * Creates a new {@link WrapperException} with the given error.
   * 
   * @param error
   */
  private WrapperException(final Throwable error) {
    this(DEFAULT_ERROR_MESSAGE, error);
  }

  /**
   * Creates a new {@link WrapperException} with the given errorMessage and
   * error.
   * 
   * @param errorMessage
   * @param error
   */
  private WrapperException(final String errorMessage, final Throwable error) {
    super(errorMessage, error);
  }

  /**
   * @param error
   * @return a new {@link WrapperException} for the given error
   */
  public static WrapperException forError(final Throwable error) {
    return new WrapperException(error);
  }

  /**
   * @param errorMessage
   * @param error
   * @return a new {@link WrapperException} for the given error with the given
   *         errorMessage
   */
  public static WrapperException forErrorMessageAndError(final String errorMessage, final Throwable error) {
    return new WrapperException(errorMessage, error);
  }
}
