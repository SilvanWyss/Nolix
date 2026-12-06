/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.multi;

/**
 * @author Silvan Wyss
 */
public interface IMultiArgumentMediator {
  /**
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link IMultiArgumentMediator} is null
   */
  void areNotNull();
}
