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

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of the argument of a
 *            {@link AbstractIterableMediator}.
 */
public abstract class AbstractIterableMediator<E> extends AbstractObjectMediator<Iterable<E>> {
  private static final IterableExaminer ITERABLE_EXAMINER = new IterableExaminer();

  private static final IterableSearcher ITERABLE_SEARCHER = new IterableSearcher();

  /**
   * Creates a new {@link AbstractIterableMediator} with the given argument.
   * 
   * @param argument
   */
  protected AbstractIterableMediator(final Iterable<E> argument) {
    super(argument);
  }

  /**
   * Creates a new {@link AbstractIterableMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  protected AbstractIterableMediator(final Iterable<E> argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * @param element
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain
   *                          the given element
   */
  public void contains(final Object element) {
    if (!ITERABLE_EXAMINER.contains(getStoredArgument(), element)) {
      throw ArgumentDoesNotContainElementException.forArgumentAndArgumentNameAndElement(
        getStoredArgument(),
        getArgumentName(),
        element);
    }
  }

  /**
   * @param condition
   * @throws RuntimeException if the given condition is null
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain an
   *                          element that fulfills the given condition
   */
  public void contains(final Predicate<E> condition) {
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
   * @param elements
   * @throws RuntimeException if the given elements is null
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain
   *                          all of the given elements
   */
  public void containsAll(final Object[] elements) {
    if (elements == null) {
      throw ArgumentIsNullException.forArgumentName(PluralLowerCaseVariableNameCatalog.ELEMENTS);
    }

    for (final var e : elements) {
      contains(e);
    }
  }

  /**
   * @param elements
   * @throws RuntimeException if the given elements is null
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain
   *                          all of the given elements
   */
  public void containsAll(final Iterable<Object> elements) {
    if (elements == null) {
      throw ArgumentIsNullException.forArgumentName(PluralLowerCaseVariableNameCatalog.ELEMENTS);
    }

    elements.forEach(this::contains);
  }

  /**
   * @param array
   * @throws RuntimeException if the given array is null
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain as
   *                          many elements as the given array
   */
  public void containsAsManyElementsAs(final Object[] array) {
    if (array == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.ARRAY);
    }

    hasElementCount(array.length);
  }

  /**
   * @param iterable
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain as
   *                          many elements as the given iterable
   */
  public void containsAsManyElementsAs(final Iterable<?> iterable) {
    final var elementCountOfIterable = ITERABLE_SEARCHER.getCount(iterable);

    hasElementCount(elementCountOfIterable);
  }

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} contains a null
   *                          element
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} contains an element
   *                          several times
   */
  public void containsDistinctNonNullElementsOnly() {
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
   * @param object
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain an
   *                          element that equals the given object
   */
  public void containsEqualing(final Object object) {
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
   * @param elements
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain
   *                          exactly the given elements
   */
  public void containsExactly(final Object... elements) {
    hasElementCount(elements.length);

    containsAll(elements);
  }

  /**
   * @param elements
   * @throws RuntimeException if the elements of the argument of the current
   *                          {@link AbstractIterableMediator} do not equal the
   *                          given elements in the same order
   */
  public void containsExactlyEqualing(final Object... elements) {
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
   * @param elements
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain
   *                          exactly the given elements in the same order
   */
  @SuppressWarnings("unchecked")
  public void containsExactlyInSameOrder(final E... elements) {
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
   * @param elements
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} does not contain
   *                          exactly the given elements in the same order
   */
  public void containsExactlyInSameOrder(final Iterable<E> elements) {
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
   * @param stringRepresentation
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain an element
   *                          with the given stringRepresentation
   */
  public void containsExactlyOneWithStringRepresentation(final String stringRepresentation) {
    if (ITERABLE_SEARCHER.getCount(getStoredArgument(), e -> e.toString().equals(stringRepresentation)) != 1) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "does not contain an element with the String representation '" + stringRepresentation + "'");
    }
  }

  /**
   * @param element
   * @throws RuntimeException if the argument of the current
   *                          {@link IterableMediator} does not contain the given
   *                          element or contains the given element for several
   *                          times
   */
  public void containsOnce(final Object element) {
    if (!ITERABLE_EXAMINER.containsOnce(getStoredArgument(), element)) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "does not contain the the given element once");
    }
  }

  /**
   * @param elementCount
   * @throws RuntimeException if the given element count is negative
   * @throws RuntimeException if the argument of this container mediator contains
   *                          less or more elements than the given element count
   *                          says
   */
  public void hasElementCount(final int elementCount) {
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
   * @param array
   * @throws RuntimeException if the given array is null
   * @throws RuntimeException if the argument of this container mediator contains
   *                          less or more elements than the given array
   */
  public void hasSameSizeAs(final double[] array) {
    if (array == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.ARRAY);
    }

    hasElementCount(array.length);
  }

  /**
   * @throws RuntimeException          if the argument of this container mediator
   *                                   is null
   * @throws NonEmptyArgumentException if the argument of this container mediator
   *                                   is empty
   */
  public void isEmpty() {
    isNotNull();

    if (!ITERABLE_EXAMINER.isEmpty(getStoredArgument())) {
      throw NonEmptyArgumentException.forArgumentAndArgumentName(getStoredArgument(), getArgumentName());
    }
  }

  /**
   * @throws RuntimeException if the argument of this container mediator is null
   * @throws RuntimeException if the argument of this container mediator is empty
   */
  public void isNotEmpty() {
    isNotNull();

    if (ITERABLE_EXAMINER.isEmpty(getStoredArgument())) {
      throw EmptyArgumentException.forArgument(getStoredArgument());
    }
  }

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractIterableMediator} is null or
   *                          contains a null element
   */
  private void containsNonNullElementsOnly() {
    isNotNull();

    final var argument = getStoredArgument();
    var oneBasedndex = 1;

    for (final var e : argument) {
      if (e == null) {
        throw //
        InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
          argument,
          getArgumentName(),
          "contains a null element at the " + oneBasedndex + "th one-based index.");
      }

      oneBasedndex++;
    }
  }
}
