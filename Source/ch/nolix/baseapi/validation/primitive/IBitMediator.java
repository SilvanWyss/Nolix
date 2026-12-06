/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.primitive;

/**
 * @author Silvan Wyss
 */
public interface IBitMediator {
  /**
   * @throws RuntimeException if the argument of the current {@link IBitMediator}
   *                          is not cleared
   */
  void isCleared();

  /**
   * @throws RuntimeException if the argument of the current {@link IBitMediator}
   *                          is not set
   */
  void isSet();
}
