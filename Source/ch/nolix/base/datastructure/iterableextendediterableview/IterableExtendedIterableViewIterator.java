/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.datastructure.iterableextendediterableview;

import java.util.Iterator;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.copyableiterator.CopyableIterator;

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of the parent {@link Iterable} of a
 *            {@link IterableExtendedIterableViewIterator}.
 */
public final class IterableExtendedIterableViewIterator<E> implements CopyableIterator<E> {
  private final Iterable<E> parentIterable;

  private final Iterator<E> internalIterator;

  private int iterationCount;

  /**
   * Creates a new {@link IterableExtendedIterableViewIterator} with the given
   * parentIterable.
   * 
   * @param parentIterable
   */
  private IterableExtendedIterableViewIterator(final Iterable<E> parentIterable) {
    Validator.assertThat(parentIterable).thatIsNamed("parent iterable").isNotNull();

    this.parentIterable = parentIterable;
    internalIterator = parentIterable.iterator();
    iterationCount = 0;
  }

  /**
   * Creates a new {@link IterableExtendedIterableViewIterator} with the given
   * parentIterable and iterationCount.
   * 
   * @param parentIterable
   * @param iterationCount
   */
  private IterableExtendedIterableViewIterator(final Iterable<E> parentIterable, final int iterationCount) {
    Validator.assertThat(iterationCount).thatIsNamed("iteration count").isNotNegative();

    this.parentIterable = parentIterable;

    internalIterator = parentIterable.iterator();
    for (var i = 0; i < iterationCount; i++) {
      internalIterator.next();
    }

    this.iterationCount = iterationCount;
  }

  /**
   * @param iterable
   * @param <T>      the type of the elements of the given iterable
   * @return a new {@link IterableExtendedIterableViewIterator} for the given
   *         iterable
   */
  public static <T> IterableExtendedIterableViewIterator<T> forIterable(final Iterable<T> iterable) {
    return new IterableExtendedIterableViewIterator<>(iterable);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public CopyableIterator<E> getCopy() {
    return new IterableExtendedIterableViewIterator<>(parentIterable, iterationCount);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasNext() {
    return internalIterator.hasNext();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E next() {
    iterationCount++;

    return internalIterator.next();
  }
}
