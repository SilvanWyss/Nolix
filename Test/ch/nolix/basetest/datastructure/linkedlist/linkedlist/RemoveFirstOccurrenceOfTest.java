/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.linkedlist.linkedlist;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.foundation.util.VoidObject;

/**
 * @author Silvan Wyss
 */
final class RemoveFirstOccurrenceOfTest {
  @Test
  void testCase_removeFirstOccurrenceOf_whenContainsTheGivenElement() {
    // setup
    final var element1 = new VoidObject();
    final var element2 = new VoidObject();
    final var element3 = new VoidObject();
    final var element4 = new VoidObject();
    final var testUnit = LinkedList.withElement(element1, element2, element3, element4);

    // execute
    testUnit.removeFirstOccurrenceOf(element3);

    // verify
    assertThat(testUnit).containsExactly(element1, element2, element4);
  }

  @Test
  void testCase_removeFirstOccurrenceOf_whenDoesNotContainTheGivenElement() {
    // setup
    final var element1 = new VoidObject();
    final var element2 = new VoidObject();
    final var element3 = new VoidObject();
    final var element4 = new VoidObject();
    final var element5 = new VoidObject();
    final var testUnit = LinkedList.withElement(element1, element2, element3, element4);

    // execute
    testUnit.removeFirstOccurrenceOf(element5);

    // verify
    assertThat(testUnit).containsExactly(element1, element2, element3, element4);
  }
}
