/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.environment.license;

/**
 * @author Silvan Wyss
 */
public interface ILongMediator {
  /**
   * @param value
   * @return a new {@link IConditionMediator} with the condition that the value of
   *         the current {@link ILongMediator} is bigger than the given value
   */
  IConditionMediator isBiggerThan(long value);
}
