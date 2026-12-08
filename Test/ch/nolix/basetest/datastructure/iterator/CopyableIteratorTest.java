/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.iterator;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.baseapi.datastructure.copyableiterator.CopyableIterator;

/**
 * @author Silvan Wyss
 */
public abstract class CopyableIteratorTest {
  protected abstract <E> CopyableIterator<E> createIteratorForEmptyContainerForType(Class<E> type);

  @SuppressWarnings("unchecked")
  protected abstract <E> CopyableIterator<E> createIteratorForContainerWithElements(final E... elements);

  @Test
  void testCase_getCopy() {
    // setup
    final var antelope = "antelope";
    final var baboon = "baboon";
    final var elephant = "elephant";
    final var lion = "lion";
    final var rhino = "rhino";
    final var zebra = "zebra";
    final var testUnit = //
    createIteratorForContainerWithElements(antelope, baboon, elephant, lion, rhino, zebra);
    FlowController.forCount(4).run(testUnit::next);

    // execute
    final var result = testUnit.getCopy();

    // verify
    assertThat(testUnit.next()).is(rhino);
    assertThat(testUnit.next()).is(zebra);
    assertThat(testUnit.hasNext()).isFalse();
    assertThat(result.next()).is(rhino);
    assertThat(result.next()).is(zebra);
    assertThat(result.hasNext()).isFalse();
  }
}
