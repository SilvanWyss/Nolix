/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.primitive;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.PositiveArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;

/**
 * @author Silvan Wyss
 */
public interface LongMediator {
  /**
   * @param min
   * @param max
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not between the given min and max
   */
  void isBetween(int min, int max);

  /**
   * @param min
   * @param max
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not between the given min and max
   */
  void isBetween(long min, long max);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not bigger than the given value
   */
  void isBiggerThan(long value);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not bigger than or does not equal the given value
   */
  void isBiggerThanOrEquals(long value);

  /**
   * @param value
   * @throws UnequalArgumentException if the argument of the current
   *                                  LongMediator does not equal the
   *                                  given value
   */
  void isEqualTo(int value);

  /**
   * @param value
   * @throws UnequalArgumentException if the argument of the current
   *                                  LongMediator does not equal the
   *                                  given value
   */
  void isEqualTo(long value);

  /**
   * @param values
   * @throws RuntimeException if the given values is null
   * @throws RuntimeException if the argument of the current LongMediator
   *                          does not equal one of the given values
   */
  void isEqualToAnyOf(long... values);

  /**
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not negative
   */
  void isNegative();

  /**
   * @param min
   * @param max
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is between the given min and max
   */
  void isNotBetween(long min, long max);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is bigger than the given value
   */
  void isNotBiggerThan(int value);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is bigger than the given value
   */
  void isNotBiggerThan(long value);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current LongMediator
   *                          equals the given value
   */
  void isNotEqualTo(long value);

  /**
   * @throws RuntimeException if the argument of htis LongMediator is
   *                          negative
   */
  void isNotNegative();

  /**
   * @throws PositiveArgumentException if the argument of the current
   *                                   LongMediator is positive
   */
  void isNotPositive();

  /**
   * @param min
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is smaller than the given min
   */
  void isNotSmallerThan(long min);

  /**
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not a port
   */
  void isPort();

  /**
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not positive
   */
  void isPositive();

  /**
   * @param value
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not smaller than the given value
   */
  void isSmallerThan(long value);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current LongMediator
   *                          is not smaller than or does not equal the given
   *                          value
   */
  void isSmallerThanOrEquals(long value);
}
