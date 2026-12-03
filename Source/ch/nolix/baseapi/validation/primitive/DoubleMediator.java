/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.primitive;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonNegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;

/**
 * @author Silvan Wyss
 */
public interface DoubleMediator {
  /**
   * @param min
   * @param max
   * @throws RuntimeException if the argument of the current
   *                          {@link DoubleMediator} is not between the
   *                          given min and max
   */
  void isBetween(double min, double max);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current
   *                          {@link DoubleMediator} is not bigger than
   *                          the given value
   */
  void isBiggerThan(double value);

  /**
   * @param value
   * @throws UnequalArgumentException if the argument of the current
   *                                  {@link DoubleMediator} does not
   *                                  equal the given value
   */
  void isEqualTo(double value);

  /**
   * @throws NonNegativeArgumentException if the argument of the current
   *                                      {@link DoubleMediator} is not
   *                                      negative
   */
  void isNegative();

  /**
   * @param value
   * @throws RuntimeException if the argument of the current
   *                          {@link DoubleMediator} is bigger than the
   *                          given value
   */
  void isNotBiggerThan(double value);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current
   *                          {@link DoubleMediator} equals the given
   *                          value
   */
  void isNotEqualTo(double value);

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link DoubleMediator} is negative
   */
  void isNotNegative();

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link DoubleMediator} is positive
   */
  void isNotPositive();

  /**
   * @param min
   * @throws RuntimeException if the argument of the current
   *                          DoubleMediator is smaller than the given min
   */
  void isNotSmallerThan(double min);

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link DoubleMediator} is not positive
   */
  void isPositive();

  /**
   * @param value
   * @throws RuntimeException if the argument of the current
   *                          {@link DoubleMediator} is not smaller than
   *                          the given value
   */
  void isSmallerThan(double value);

  /**
   * @param maxDeviation
   * @return a new {@link IDoubleDeviationMediator} for the argument and
   *         argumentName of the current {@link DoubleMediator} and the
   *         given maxDeviation
   * @throws RuntimeException if the given maxDeviation is negative
   */
  IDoubleDeviationMediator withMaxDeviation(double maxDeviation);
}
