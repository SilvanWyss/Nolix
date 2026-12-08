/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.foundation.linkedlist;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.foundation.linkedlist.SimpleLinkedList;

/**
 * @author Silvan Wyss
 */
final class SimpleLinkedListTest {
  @Test
  void testCase_withElements() {
    // setup
    final var elements = ImmutableList.withElements("elephant", "lion", "zebra");

    // execute
    final var result = SimpleLinkedList.withElements(elements);

    // verify
    assertThat(result).containsExactlyInSameOrder(elements);
  }
}
