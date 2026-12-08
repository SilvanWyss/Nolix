/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.arraylist;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.arraylist.ArrayList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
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
}
