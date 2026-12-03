/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.errorcontrol.errormapping;

import ch.nolix.base.foundation.linkedlist.SimpleLinkedList;

/**
 * @author Silvan Wyss
 */
public final class StackTraceMapper {
  private static final ErrorMessageExtractor ERROR_MESSAGE_EXTRACTOR = new ErrorMessageExtractor();

  /**
   * Prevents that an instance of the {@link StackTraceMapper} can be created.
   */
  private StackTraceMapper() {
  }

  /**
   * @param error
   * @return the stack trace of the given error
   */
  public static String[] mapErrorToStackTrace(final Throwable error) {
    final SimpleLinkedList<String> list = SimpleLinkedList.createEmpty();

    mapStackTraceElementsOfErrorIntoList(error, list);

    var cause = error.getCause();
    while (cause != null) {
      mapCauseStackTraceIntoList(cause, list);
      cause = cause.getCause();
    }

    return SimpleLinkedList.createArrayFromList(list);
  }

  /**
   * Maps the stack trace of the given cause into the given list.
   * 
   * @param cause
   * @param list
   */
  private static void mapCauseStackTraceIntoList(final Throwable cause, final SimpleLinkedList<String> list) {
    final var errorMessage = ERROR_MESSAGE_EXTRACTOR.getMessageOfError(cause);

    list.addAtEnd("Cause: " + cause.getClass().getSimpleName() + ": " + errorMessage);

    mapStackTraceElementsOfErrorIntoList(cause, list);
  }

  /**
   * Maps the stack trace elements of the given error into the given list.
   * 
   * @param error
   * @param list
   */
  private static void mapStackTraceElementsOfErrorIntoList(
    final Throwable error,
    final SimpleLinkedList<String> list) {
    for (final var t : error.getStackTrace()) {
      list.addAtEnd(t.toString());
    }
  }
}
