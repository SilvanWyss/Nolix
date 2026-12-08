/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.extendediterableview;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.extendediterableview.ExtendedIterableView;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.basetest.datastructure.extendediterable.ExtendedIterableTest;

/**
 * @author Silvan Wyss
 */
final class ExtendedIterableViewTest extends ExtendedIterableTest {
  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  protected <E> ExtendedIterable<E> createContainerWithElements(E... elements) {
    return ExtendedIterableView.forArray(elements);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected <E> ExtendedIterable<E> createEmptyContainerForType(final Class<E> type) {
    return ExtendedIterableView.createEmpty();
  }

  @Test
  void testCase_containsEqualing() {
    // setup
    final String[] array1 = { "apple", "banana", "cerish" };
    final String[] array2 = { "antelope", "baboon", "lion" };
    final String[] array3 = { "flower", "tree", "palm" };

    // execute
    final var testUnit = ExtendedIterableView.forArrays(array1, array2, array3);

    // execute
    assertThat(testUnit.containsEqual("apple")).isTrue();
    assertThat(testUnit.containsEqual("banana")).isTrue();
    assertThat(testUnit.containsEqual("cerish")).isTrue();
    assertThat(testUnit.containsEqual("antelope")).isTrue();
    assertThat(testUnit.containsEqual("baboon")).isTrue();
    assertThat(testUnit.containsEqual("lion")).isTrue();
    assertThat(testUnit.containsEqual("flower")).isTrue();
    assertThat(testUnit.containsEqual("tree")).isTrue();
    assertThat(testUnit.containsEqual("palm")).isTrue();
    assertThat(testUnit.containsEqual("jupiter")).isFalse();
    assertThat(testUnit.containsEqual("saturn")).isFalse();
    assertThat(testUnit.containsEqual("uranus")).isFalse();
  }

  @Test
  void testCase_getStoredAtOneBasedIndex() {
    // setup
    final String[] array1 = { "apple", "banana", "cerish" };
    final String[] array2 = { "antelope", "baboon", "elephant" };
    final String[] array3 = { "flower", "tree", "palm" };

    // execute
    final var testUnit = ExtendedIterableView.forArrays(array1, array2, array3);

    // verify
    assertThat(testUnit.getStoredAtOneBasedIndex(1)).isEqualTo("apple");
    assertThat(testUnit.getStoredAtOneBasedIndex(2)).isEqualTo("banana");
    assertThat(testUnit.getStoredAtOneBasedIndex(3)).isEqualTo("cerish");
    assertThat(testUnit.getStoredAtOneBasedIndex(4)).isEqualTo("antelope");
    assertThat(testUnit.getStoredAtOneBasedIndex(5)).isEqualTo("baboon");
    assertThat(testUnit.getStoredAtOneBasedIndex(6)).isEqualTo("elephant");
    assertThat(testUnit.getStoredAtOneBasedIndex(7)).isEqualTo("flower");
    assertThat(testUnit.getStoredAtOneBasedIndex(8)).isEqualTo("tree");
    assertThat(testUnit.getStoredAtOneBasedIndex(9)).isEqualTo("palm");
  }

  @Test
  void testCase_getStoredSelected() {
    // setup
    final String[] array1 = { "A", "AA", "AAA" };
    final String[] array2 = { "B", "BB", "BBB" };
    final String[] array3 = { "C", "CC", "CCC" };

    // execute
    final var testUnit = ExtendedIterableView.forArrays(array1, array2, array3);

    // verify
    assertThat(testUnit.getStoredSelected(s -> s.length() == 1).toString()).isEqualTo("A,B,C");
    assertThat(testUnit.getStoredSelected(s -> s.length() == 2).toString()).isEqualTo("AA,BB,CC");
    assertThat(testUnit.getStoredSelected(s -> s.length() == 3).toString()).isEqualTo("AAA,BBB,CCC");
  }
}
