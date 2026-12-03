/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.primitive;

/**
 * @author Silvan Wyss
 */
public interface BitMediator {
  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link BitMediator} is not cleared
   */
  void isCleared();

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link BitMediator} is not set
   */
  void isSet();
}
