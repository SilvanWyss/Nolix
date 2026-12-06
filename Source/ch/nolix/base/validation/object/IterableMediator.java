/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.object;

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of the argument of a
 *            {@link IterableMediator}
 */
public final class IterableMediator<E> extends AbstractIterableMediator<E> {
  /**
   * Creates a new {@link IterableMediator} for the given argument.
   * 
   * @param argument
   */
  private IterableMediator(final Iterable<E> argument) {
    super(argument);
  }

  /**
   * Creates a new {@link IterableMediator} for the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   * @throws RuntimeException if the given argumentName is null or blank
   */
  private IterableMediator(final Iterable<E> argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * @param argument
   * @param <T>      the type of the elements of the given argument
   * @return a new {@link IterableMediator} for the given argument
   */
  public static <T> IterableMediator<T> forArgument(final Iterable<T> argument) {
    return new IterableMediator<>(argument);
  }

  /**
   * @param argument
   * @param argumentName
   * @param <T>          the type of the elements of the given argument
   * @return a new {@link IterableMediator} for the given argument and
   *         argumentName
   * @throws RuntimeException if the given argumentName is null or blank
   */
  public static <T> IterableMediator<T> forArgumentAndArgumentName(
    final Iterable<T> argument,
    final String argumentName) {
    return new IterableMediator<>(argument, argumentName);
  }
}
