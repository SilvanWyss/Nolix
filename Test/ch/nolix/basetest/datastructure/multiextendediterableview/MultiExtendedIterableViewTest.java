/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.multiextendediterableview;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.datastructure.multiextendediterableview.MultiExtendedIterableView;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.basetest.datastructure.extendediterable.ExtendedIterableTest;

/**
 * @author Silvan Wyss
 */
final class MultiExtendedIterableViewTest extends ExtendedIterableTest {
  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  protected <E> ExtendedIterable<E> createContainerWithElements(E... elements) {
    final var container = ImmutableList.withElements(elements);

    return MultiExtendedIterableView.forIterables(container);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected <E> ExtendedIterable<E> createEmptyContainerForType(Class<E> type) {
    return MultiExtendedIterableView.forEmpty();
  }

  @Test
  void testCase_forArray() {
    // setup
    final var array1 = new String[] { "x", "xx" };
    final var array2 = new String[] { "y", "yy" };
    final var array3 = new String[] { "z", "zz" };

    // execute
    final var result = MultiExtendedIterableView.forArrays(array1, array2, array3);

    // verify
    assertThat(result).containsExactlyInSameOrder("x", "xx", "y", "yy", "z", "zz");
  }
}
