/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.multi;

/**
 * @author Silvan Wyss
 * @param <A> the type of the arguments of a
 *            {@link MultiArgumentMediator}.
 */
public interface MultiArgumentMediator<A> {
  /**
   * @throws RuntimeException if one of the arguments of the current
   *                          {@link MultiArgumentMediator} is null
   */
  void areNotNull();
}
