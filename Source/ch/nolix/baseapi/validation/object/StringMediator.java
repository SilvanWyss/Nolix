/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.object;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonEmptyArgumentException;

/**
 * @author Silvan Wyss
 */
public interface StringMediator extends ObjectMediator<String> {
  /**
   * @param length
   * @throws RuntimeException if the given length is negative
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} does not have the
   *                          given length
   */
  void hasLength(int length);

  /**
   * @throws RuntimeException          if the argument of the current
   *                                   {@link StringMediator} is null
   * @throws NonEmptyArgumentException if the argument of the current
   *                                   {@link StringMediator} is not empty
   */
  void isEmpty();

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is blank
   */
  void isNotBlank();

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is empty
   */
  void isNotEmpty();

  /**
   * @param maxLength
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is longer than the
   *                          given max length says
   */
  void isNotLongerThan(int maxLength);

  /**
   * @param minLength
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is shorter than the
   *                          given min length says
   */
  void isNotShorterThan(int minLength);

  /**
   * @param regularExpression
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} does not match the
   *                          given regularExpression
   */
  void matches(String regularExpression);

  /**
   * @param prefix
   * @throws RuntimeException if the given prefix is null
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link StringMediator} does not start with
   *                          the given prefix
   */
  void startsWith(String prefix);
}
