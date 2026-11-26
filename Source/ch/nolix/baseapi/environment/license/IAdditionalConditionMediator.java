/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.environment.license;

/**
 * @author Silvan Wyss
 */
public interface IAdditionalConditionMediator {
  /**
   * @param value
   * @return a new {@link ILongMediator} for the given value
   */
  ILongMediator andWhen(long value);
}
