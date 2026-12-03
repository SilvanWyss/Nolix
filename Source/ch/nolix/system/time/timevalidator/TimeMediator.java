/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.time.timevalidator;

import ch.nolix.base.validation.object.AbstractObjectMediator;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public final class TimeMediator extends AbstractObjectMediator<ITime> {
  /**
   * Creates a new {@link TimeMediator} with the given argumentName and
   * argument.
   * 
   * @param argumentName
   * @param argument
   */
  private TimeMediator(final String argumentName, final ITime argument) {
    super(argument, argumentName);
  }

  /**
   * @param argumentName
   * @param argument
   * @return a new {@link TimeMediator} for the given argument with the given
   *         argumentName
   */
  public static TimeMediator forArgumentNameAndArgument(final String argumentName, final ITime argument) {
    return new TimeMediator(argumentName, argument);
  }
}
