/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.time.timevalidator;

import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public final class TimeValidator {
  /**
   * Prevents that an instance of the {@link TimeValidator} can be created.
   */
  private TimeValidator() {
  }

  /**
   * @param time
   * @return a new {@link NamableTimeMediator} for the given time
   */
  public static NamableTimeMediator assertThat(final ITime time) {
    return NamableTimeMediator.forArgument(time);
  }
}
