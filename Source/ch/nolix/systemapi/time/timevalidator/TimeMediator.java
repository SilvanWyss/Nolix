/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.time.timevalidator;

import ch.nolix.baseapi.validation.object.ObjectMediator;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public interface TimeMediator extends ObjectMediator<ITime> {
  /**
   * @param time
   * @throws RuntimeException if the argument of the current
   *                          {@link TimeMediator} is not after the given
   *                          time
   */
  void isAfter(ITime time);

  /**
   * @param time
   * @throws RuntimeException if the argument of the current
   *                          {@link TimeMediator} is not before the given
   *                          time
   */
  void isBefore(ITime time);
}
