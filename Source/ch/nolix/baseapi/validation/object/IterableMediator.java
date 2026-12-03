/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.object;

import java.util.function.Predicate;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonEmptyArgumentException;

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of the argument of a
 *            {@link IterableMediator}.
 */
public interface IterableMediator<E> extends ObjectMediator<Iterable<E>> {
  /**
   * @param element
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain
   *                          the given element
   */
  void contains(Object element);

  /**
   * @param condition
   * @throws RuntimeException if the given condition is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain an
   *                          element that fulfills the given condition
   */
  void contains(Predicate<E> condition);

  /**
   * @param elements
   * @throws RuntimeException if the given elements is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain
   *                          all of the given elements
   */
  void containsAll(Iterable<Object> elements);

  /**
   * @param elements
   * @throws RuntimeException if the given elements is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain
   *                          all of the given elements
   */
  void containsAll(Object[] elements);

  /**
   * @param iterable
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain as
   *                          many elements as the given iterable
   */
  void containsAsManyElementsAs(Iterable<?> iterable);

  /**
   * @param array
   * @throws RuntimeException if the given array is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain as
   *                          many elements as the given array
   */
  void containsAsManyElementsAs(Object[] array);

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} contains a null
   *                          element
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} contains an element
   *                          several times
   */
  void containsDistinctNonNullElementsOnly();

  /**
   * @param object
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain an
   *                          element that equals the given object
   */
  void containsEqualing(Object object);

  /**
   * @param elements
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain
   *                          exactly the given elements
   */
  void containsExactly(Object... elements);

  /**
   * @param elements
   * @throws RuntimeException if the elements of the argument of the current
   *                          {@link IterableMediator} do not equal the
   *                          given elements in the same order
   */
  void containsExactlyEqualing(Object... elements);

  /**
   * @param elements
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain
   *                          exactly the given elements in the same order
   */
  @SuppressWarnings("unchecked")
  void containsExactlyInSameOrder(E... elements);

  /**
   * @param elements
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain
   *                          exactly the given elements in the same order
   */
  void containsExactlyInSameOrder(Iterable<E> elements);

  /**
   * @param stringRepresentation
   * @throws RuntimeException if the argument of the current
   *                          IterableMediator does not contain an element
   *                          with the given stringRepresentation
   */
  void containsExactlyOneWithStringRepresentation(String stringRepresentation);

  /**
   * @param element
   * @throws RuntimeException if the argument of the current
   *                          IterableMediator does not contain the given
   *                          element or contains the given element for several
   *                          times
   */
  void containsOnce(Object element);

  /**
   * @param elementCount
   * @throws RuntimeException if the given element count is negative
   * @throws RuntimeException if the argument of this container mediator contains
   *                          less or more elements than the given element count
   *                          says
   */
  void hasElementCount(int elementCount);

  /**
   * @param array
   * @throws RuntimeException if the given array is null
   * @throws RuntimeException if the argument of this container mediator contains
   *                          less or more elements than the given array
   */
  void hasSameSizeAs(double[] array);

  /**
   * @throws RuntimeException          if the argument of this container mediator
   *                                   is null
   * @throws NonEmptyArgumentException if the argument of this container mediator
   *                                   is empty
   */
  void isEmpty();

  /**
   * @throws RuntimeException if the argument of this container mediator is null
   * @throws RuntimeException if the argument of this container mediator is empty
   */
  void isNotEmpty();
}
