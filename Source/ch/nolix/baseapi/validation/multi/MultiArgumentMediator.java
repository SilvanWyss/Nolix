/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.multi;

/**
 * @author Silvan Wyss
 */
public interface MultiArgumentMediator {
  /**
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link MultiArgumentMediator} is null
   */
  void areNotNull();
}
