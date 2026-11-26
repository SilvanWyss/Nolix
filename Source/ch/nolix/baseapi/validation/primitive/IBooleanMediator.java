/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.primitive;

/**
 * @author Silvan Wyss
 */
public interface IBooleanMediator {
  /**
   * @param value
   * @throws RuntimeException if the argument of the current
   *                          {@link IBooleanMediator} is not the given value
   */
  void is(boolean value);

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link IBooleanMediator} is not false
   */
  void isFalse();

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link IBooleanMediator} is not true
   */
  void isTrue();
}
