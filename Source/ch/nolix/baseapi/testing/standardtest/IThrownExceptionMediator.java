/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.testing.standardtest;

/**
 * @author Silvan Wyss
 */
public interface IThrownExceptionMediator {
  /**
   * Generates an error if the exception of the current
   * {@link IThrownExceptionMediator} does not have a message.
   */
  void withMessage();

  /**
   * Generates an error if the exception of the current
   * {@link IThrownExceptionMediator} does not have the given message.
   *
   * @param message
   * @throws RuntimeException if the given message is null
   */
  void withMessage(String message);

  /**
   * Generates an error if the exception of the current
   * {@link IThrownExceptionMediator} does not have a message that matches the
   * given regex
   *
   * @param regex
   * @throws RuntimeException if the given regex is null
   */
  void withMessageThatMatches(String regex);

  /**
   * Generates an error if the exception of the current
   * {@link IThrownExceptionMediator} has a message.
   */
  void withoutMessage();
}
