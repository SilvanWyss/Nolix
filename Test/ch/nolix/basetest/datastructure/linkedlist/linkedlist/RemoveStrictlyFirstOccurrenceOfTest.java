/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.linkedlist.linkedlist;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotContainElementException;

/**
 * @author Silvan Wyss
 */
final class RemoveStrictlyFirstOccurrenceOfTest {
  @Test
  void testCase_removeStrictlyFirstOccurrenceOf_whenContainsTheGivenElement() {
    // setup
    final var element1 = new VoidObject();
    final var element2 = new VoidObject();
    final var element3 = new VoidObject();
    final var element4 = new VoidObject();
    final var testUnit = LinkedList.withElement(element1, element2, element3, element4);

    // execute
    testUnit.removeStrictlyFirstOccurrenceOf(element3);

    // verify
    assertThat(testUnit).containsExactly(element1, element2, element4);
  }

  @Test
  void testCase_removeStrictlyFirstOccurrenceOf_whenDoesNotContainTheGivenElement() {
    // setup
    final var element1 = new VoidObject();
    final var element2 = new VoidObject();
    final var element3 = new VoidObject();
    final var element4 = new VoidObject();
    final var element5 = new VoidObject();
    final var testUnit = LinkedList.withElement(element1, element2, element3, element4);

    // execute & verify
    assertThatRunning(() -> testUnit.removeStrictlyFirstOccurrenceOf(element5))
      .throwsException()
      .ofType(ArgumentDoesNotContainElementException.class);
  }
}
