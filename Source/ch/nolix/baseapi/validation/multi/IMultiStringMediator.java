/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.multi;

/**
 * @author Silvan Wyss
 */
public interface IMultiStringMediator {
  /**
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link IMultiStringMediator} is null or blank
   */
  void areNotBlank();

  /**
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link IMultiStringMediator} is null or empty
   */
  void areNotEmpty();
}
