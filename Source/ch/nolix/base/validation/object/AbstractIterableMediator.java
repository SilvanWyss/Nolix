/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.object;

import java.util.Iterator;
import java.util.Objects;
import java.util.function.Predicate;

import ch.nolix.base.commontype.iterableexaminer.IterableExaminer;
import ch.nolix.base.commontype.iterablesearcher.IterableSearcher;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotContainElementException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonEmptyArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PluralLowerCaseVariableNameCatalog;
import ch.nolix.baseapi.validation.object.IIterableMediator;

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of the argument of a
 *            {@link AbstractIterableMediator}
 */
public abstract class AbstractIterableMediator<E>
extends AbstractObjectMediator<Iterable<E>>
implements IIterableMediator<E> {
  private static final IterableExaminer ITERABLE_EXAMINER = new IterableExaminer();

  private static final IterableSearcher ITERABLE_SEARCHER = new IterableSearcher();

  /**
   * Creates a new {@link AbstractIterableMediator} for the given argument.
   * 
   * @param argument
   */
  protected AbstractIterableMediator(final Iterable<E> argument) {
    super(argument);
  }

  /**
   * Creates a new {@link AbstractIterableMediator} for the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   * @throws RuntimeException if the given argumentName is null or blank
   */
  protected AbstractIterableMediator(final Iterable<E> argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void contains(final Object element) {
    if (!ITERABLE_EXAMINER.contains(getStoredArgument(), element)) {
      throw ArgumentDoesNotContainElementException.forArgumentAndArgumentNameAndElement(
        getStoredArgument(),
        getArgumentName(),
        element);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void contains(final Predicate<E> condition) {
    if (condition == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.CONDITION);
    }

    var found = false;

    for (final E e : getStoredArgument()) {
      if (condition.test(e)) {
        found = true;
        break;
      }
    }

    if (!found) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(
        getStoredArgument(),
        "does not contain an element that fulfils the given condition");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsAll(final Object[] elements) {
    if (elements == null) {
      throw ArgumentIsNullException.forArgumentName(PluralLowerCaseVariableNameCatalog.ELEMENTS);
    }

    for (final var e : elements) {
      contains(e);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsAll(final Iterable<Object> elements) {
    if (elements == null) {
      throw ArgumentIsNullException.forArgumentName(PluralLowerCaseVariableNameCatalog.ELEMENTS);
    }

    elements.forEach(this::contains);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsAsManyElementsAs(final Object[] array) {
    if (array == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.ARRAY);
    }

    hasElementCount(array.length);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsAsManyElementsAs(final Iterable<?> iterable) {
    final var elementCountOfIterable = ITERABLE_SEARCHER.getCount(iterable);

    hasElementCount(elementCountOfIterable);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsDistinctNonNullElementsOnly() {
    containsNonNullElementsOnly();

    final var argument = getStoredArgument();

    for (final var e : argument) {
      if (ITERABLE_SEARCHER.getCountOf(argument, e) > 1) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          argument,
          getArgumentName(),
          "contains the element '" + e + "' multiple times.");
      }
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsEqualing(final Object object) {
    isNotNull();

    final var argument = getStoredArgument();
    var found = false;

    for (final E e : argument) {
      if (Objects.equals(e, object)) {
        found = true;
        break;
      }
    }

    if (!found) {
      throw //
      InvalidArgumentException.forArgumentAndErrorPredicate(
        argument,
        "does not contain an element that equals '" + object + "'");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsExactly(final Object... elements) {
    hasElementCount(elements.length);

    containsAll(elements);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsExactlyEqualing(final Object... elements) {
    containsAsManyElementsAs(elements);

    var index = 0;
    for (final var e : getStoredArgument()) {
      if (!Objects.equals(e, elements[index])) {
        throw InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          e,
          (index + 1) + "th element",
          "does not equal the element '" + elements[index] + "'");
      }

      index++;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public final void containsExactlyInSameOrder(final E... elements) {
    containsAsManyElementsAs(elements);

    var index = 0;
    for (final var e : getStoredArgument()) {
      if (e != elements[index]) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          e,
          (index + 1) + "th element",
          "is not the same as the element '" + elements[index] + "'");
      }

      index++;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsExactlyInSameOrder(final Iterable<E> elements) {
    containsAsManyElementsAs(elements);

    final var iterator = elements.iterator();
    var index = 1;
    for (final var e : getStoredArgument()) {
      final var element = iterator.next();

      if (e != element) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          e,
          index + "th element",
          "is not the same as the element '" + element + "'");
      }

      index++;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsExactlyOneWithStringRepresentation(final String stringRepresentation) {
    if (ITERABLE_SEARCHER.getCount(getStoredArgument(), e -> e.toString().equals(stringRepresentation)) != 1) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "does not contain an element with the String representation '" + stringRepresentation + "'");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void containsOnce(final Object element) {
    if (!ITERABLE_EXAMINER.containsOnce(getStoredArgument(), element)) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "does not contain the the given element once");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void hasElementCount(final int elementCount) {
    if (elementCount < 0) {
      throw //
      NegativeArgumentException.forArgumentAndArgumentName(elementCount, LowerCaseVariableNameCatalog.ELEMENT_COUNT);
    }

    isNotNull();

    var actualElementCount = 0;

    Iterator<E> iterator = getStoredArgument().iterator();
    while (iterator.hasNext()) {
      actualElementCount++;

      if (actualElementCount > elementCount) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          getStoredArgument(),
          getArgumentName(),
          "contains more than " + elementCount + " elements");
      }

      iterator.next();
    }

    if (actualElementCount < elementCount) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "contains less than " + elementCount + " elements");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void hasSameSizeAs(final double[] array) {
    if (array == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.ARRAY);
    }

    hasElementCount(array.length);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isEmpty() {
    isNotNull();

    if (!ITERABLE_EXAMINER.isEmpty(getStoredArgument())) {
      throw NonEmptyArgumentException.forArgumentAndArgumentName(getStoredArgument(), getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotEmpty() {
    isNotNull();

    if (ITERABLE_EXAMINER.isEmpty(getStoredArgument())) {
      throw EmptyArgumentException.forArgument(getStoredArgument());
    }
  }

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} is null or contains
   *                          a null element
   */
  private void containsNonNullElementsOnly() {
    isNotNull();

    final var argument = getStoredArgument();
    var oneBasedIndex = 1;

    for (final var e : argument) {
      if (e == null) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          argument,
          getArgumentName(),
          "contains a null element at the " + oneBasedIndex + "th one-based index.");
      }

      oneBasedIndex++;
    }
  }
}
