/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.arraylist;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.arraylist.ArrayList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.basetest.datastructure.extendediterable.ExtendedIterableTest;

/**
 * @author Silvan Wyss
 */
final class ArrayListTest extends ExtendedIterableTest {
  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  protected <E> ExtendedIterable<E> createContainerWithElements(final E... elements) {
    return ArrayList.withElements(elements);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected <E> ExtendedIterable<E> createEmptyContainerForType(final Class<E> type) {
    return ArrayList.createEmpty();
  }

  @Test
  void testCase_addAtEnd_whenDoesNotHaveAvailableCapacity() {
    // setup
    final var elements = new String[] { "antelope", "baboon", "elephant", "lion", "rhino", "zebra" };
    final var testUnit = ArrayList.withInitialCapacity(5);

    // execute
    testUnit.addAtEnd(elements);

    // verify
    assertThat(testUnit).containsAll(elements);
  }

  @Test
  void testCase_addAtEnd_whenHasAvailableCapacity() {
    // setup
    final var elements = new String[] {};
    final var testUnit = ArrayList.withInitialCapacity(10);

    // execute
    testUnit.addAtEnd(elements);

    // verify
    assertThat(testUnit).containsAll(elements);
  }

  @Test
  void testCase_clear_whenContainsAny() {
    // setup
    final var testUnit = ArrayList.withElements("antelope", "baboon", "elephant", "lion", "rhino", "zebra");

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit).isEmpty();
  }

  @Test
  void testCase_clear_whenIsEmpty() {
    // setup
    final ArrayList<String> testUnit = ArrayList.createEmpty();

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit).isEmpty();
  }

  @Test
  void testCase_getCopy() {
    // setup
    final var testUnit = ArrayList.withElements("antelope", "baboon", "elephant", "lion", "rhino", "zebra");

    // execute
    final var result = testUnit.getCopy();

    // verify
    assertThat(result).containsExactlyInSameOrder(testUnit);
  }

  @Test
  void testCase_withElements_whenGivenArray() {
    // setup
    final var elements = new String[] { "antelope", "baboon", "elephant", "lion", "rhino", "zebra" };

    // execute
    final var result = ArrayList.withElements(elements);

    // verify
    assertThat(result).containsExactlyInSameOrder(elements);
  }

  @Test
  void testCase_withInitialCapacity() {
    // execute
    final var result = ArrayList.withInitialCapacity(10);

    // verify
    assertThat(result).isEmpty();
  }

  @Test
  void testCase_withInitialCapacity_whenGivenInitialCapacityIsNegative() {
    // execute & verify
    assertThatRunning(() -> ArrayList.withInitialCapacity(-1))
      .throwsException()
      .ofType(NegativeArgumentException.class)
      .withMessage("The given initial capacity '-1' is negative.");
  }
}
