/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.object;

import java.util.function.Predicate;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNotNullException;

/**
 * @author Silvan Wyss
 * @param <A> the type of the argument of an {@link ObjectMediator}.
 */
public interface ObjectMediator<A> {
  /**
   * @param condition
   * @throws RuntimeException if the given condition is null
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} does not fulfill the
   *                          given condition
   */
  void fulfills(Predicate<A> condition);

  /**
   * @param object
   * @throws RuntimeException if the given object is null
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} does not have the
   *                          same {@link String} representation as the given
   *                          object
   */
  void hasSameStringRepresentationAs(Object object);

  /**
   * @param stringRepresentation
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} does not have the
   *                          given stringRepresentation
   */
  void hasStringRepresentation(String stringRepresentation);

  /**
   * @param object
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} is not (!) the given
   *                          object
   */
  void is(Object object);

  /**
   * @param object
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} does not equal the
   *                          given object
   */
  void isEqualTo(Object object);

  /**
   * @param object
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} is the given object
   */
  void isNot(Object object);

  /**
   * @param object
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} equals the given
   *                          object
   */
  void isNotEqualTo(A object);

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} is null
   */
  void isNotNull();

  /**
   * @throws ArgumentIsNotNullException if the argument of the current
   *                                    {@link ObjectMediator} is not (!)
   *                                    null
   */
  void isNull();

  /**
   * @param type
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link ObjectMediator} is not of the given
   *                          type
   */
  void isOfType(Class<?> type);
}
