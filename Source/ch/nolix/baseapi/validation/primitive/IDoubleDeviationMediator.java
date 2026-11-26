/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.primitive;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;

/**
 * @author Silvan Wyss
 */
public interface IDoubleDeviationMediator {
  /**
   * @param value
   * @throws UnequalArgumentException if the argument of this named double
   *                                  deviation mediator does not equal the given
   *                                  value with a deviation that is not bigger
   *                                  than the max deviation of this named double
   *                                  deviation mediator
   */
  void isEqualTo(double value);
}
