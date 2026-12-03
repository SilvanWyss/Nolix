/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.datastructure.arraylist;

import ch.nolix.base.commontype.iteratorvalidator.IteratorValidator;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.copyableiterator.CopyableIterator;

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of the parent array of a
 *            {@link ArrayListIterator}
 */
public final class ArrayListIterator<E> implements CopyableIterator<E> {
  private static final IteratorValidator ITERATOR_VALIDATOR = new IteratorValidator();

  private final E[] parentArray;

  private final int maxNextIndex;

  private int nextIndex;

  /**
   * Creates a new {@link ArrayListIterator} with the given parrentArray and
   * maxNextIndex.
   * 
   * @param parrentArray
   * @param maxNextIndex
   */
  private ArrayListIterator(final E[] parrentArray, final int maxNextIndex) {
    Validator.assertThat(parrentArray).thatIsNamed("parent array").isNotNull();
    Validator.assertThat(maxNextIndex).thatIsNamed("max next index").isNotNegative();

    this.parentArray = parrentArray; // NOSONAR: An ArrayIterator operates on the original instance.
    this.maxNextIndex = maxNextIndex;
    nextIndex = 0;
  }

  /**
   * Creates a new {@link ArrayListIterator} with the given parrentArray,
   * startIndex and maxNexIndex.
   * 
   * @param parrentArray
   * @param startIndex
   * @param maxNexIndex
   */
  private ArrayListIterator(final E[] parrentArray, final int startIndex, final int maxNexIndex) {
    Validator.assertThat(parrentArray).thatIsNamed("parent array").isNotNull();
    Validator.assertThat(startIndex).thatIsNamed("start index").isNotNegative();
    Validator.assertThat(maxNexIndex).thatIsNamed("max next index").isBiggerThanOrEquals(startIndex);

    this.parentArray = parrentArray; // NOSONAR: An ArrayIterator operates on the original instance.
    this.maxNextIndex = maxNexIndex;
    nextIndex = startIndex;
  }

  /**
   * @param array
   * @param maxNextIndex
   * @param <T>          the type of the elements of the given array
   * @return a new {@link ArrayListIterator} for the given array that iterates
   *         until the given maxNextIndex
   */
  public static <T> ArrayListIterator<T> forArrayAndMaxNextIndex(final T[] array, final int maxNextIndex) {
    return new ArrayListIterator<>(array, maxNextIndex);
  }

  /**
   * @param array
   * @param startIndex
   * @param maxIndex
   * @param <T>        the type of the elements of the given array
   * @return a new {@link ArrayListIterator} for the given array that starts at
   *         the given startIndex and iterates until the given maxIndex
   */
  public static <T> ArrayListIterator<T> forArrayAndStartIndexAndMaxNextIndex(
    final T[] array,
    final int startIndex,
    final int maxIndex) {
    return new ArrayListIterator<>(array, startIndex, maxIndex);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public CopyableIterator<E> getCopy() {
    return forArrayAndStartIndexAndMaxNextIndex(parentArray, nextIndex, maxNextIndex);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasNext() {
    return nextIndex < maxNextIndex;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E next() {
    assertHasNext();

    return nextWhenHasNext();
  }

  /**
   * @throws RuntimeException if the current {@link ArrayListIterator} does not
   *                          have a next element
   */
  private void assertHasNext() {
    ITERATOR_VALIDATOR.assertHasNext(this);
  }

  /**
   * @return the next element of the current {@link ArrayListIterator} for the
   *         case that the current {@link ArrayListIterator} has a next element
   */
  private E nextWhenHasNext() {
    final var element = parentArray[nextIndex];

    nextIndex++;

    return element;
  }
}
