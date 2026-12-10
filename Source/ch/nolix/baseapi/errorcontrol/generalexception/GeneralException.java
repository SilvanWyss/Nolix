/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.errorcontrol.generalexception;

@SuppressWarnings("serial")
public final class GeneralException extends RuntimeException {
  /**
   * Creates a new {@link GeneralException} with the given errorMessage.
   * 
   * @param errorMessage
   */
  private GeneralException(final String errorMessage) {
    super(getValidErrorMessageOfErrorMessage(errorMessage));
  }

  /**
   * @param errorMessage
   * @return a new {@link GeneralException} with the given errorMessage
   */
  public static GeneralException withErrorMessage(final String errorMessage) {
    return new GeneralException(errorMessage);
  }

  /**
   * @param errorMessage
   * @return a valid error message of the given errorMessage
   * @throws RuntimeException if the given errorMessage is null or blank
   */
  private static String getValidErrorMessageOfErrorMessage(final String errorMessage) {
    if (errorMessage == null) {
      throw new IllegalArgumentException("The given error message is null.");
    }

    if (errorMessage.isBlank()) {
      throw GeneralException.withErrorMessage("The given error message is blank.");
    }

    return errorMessage;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean equals(final Object object) {
    if (object instanceof final GeneralException generalException) {
      return getMessage().equals(generalException.getMessage());
    }

    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int hashCode() {
    return getMessage().hashCode();
  }
}
