/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.foundation.immutablelist;

import java.util.Iterator;

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of a {@link SimpleImmutableList}.
 */
public final class SimpleImmutableList<E> implements Iterable<E> {
  private final E[] elements;

  /**
   * Creates a new {@link SimpleImmutableList}.
   */
  @SuppressWarnings("unchecked")
  private SimpleImmutableList() {
    elements = (E[]) new Object[0];
  }

  /**
   * Creates a new {@link SimpleImmutableList} with the given paramElements.
   * 
   * @param paramElements
   */
  private SimpleImmutableList(final E[] paramElements) {
    elements = paramElements.clone();
  }

  /**
   * @param <T> the type of the elements of the created
   *            {@link SimpleImmutableList}
   * @return a new empty {@link SimpleImmutableList}
   */
  public static <T> SimpleImmutableList<T> createEmptyList() {
    return new SimpleImmutableList<>();
  }

  /**
   * @param array
   * @param <T>   the type of the elements of the given array
   * @return a new {@link SimpleImmutableList} with the elements of the given
   *         array
   */
  public static <T> SimpleImmutableList<T> withElements(final T[] array) {
    return new SimpleImmutableList<>(array);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Iterator<E> iterator() {
    return SimpleImmutableListIterator.forArray(elements);
  }
}
