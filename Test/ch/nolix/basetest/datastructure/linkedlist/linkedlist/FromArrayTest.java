/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.linkedlist.linkedlist;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class FromArrayTest {
  @Test
  void testCase_fromArray_whenGivenArrayContains1Element() {
    // setup
    final var elephant = "elephant";
    final var array = new String[] { elephant };

    // execute
    final var result = LinkedList.fromArray(array);

    // verify
    assertThat(result).containsExactlyInSameOrder(elephant);
  }

  @Test
  void testCase_fromArray_whenGivenArrayContainsANullElement() {
    // setup
    final var array = new String[] { "lephant", "lion", null, "zebra" };

    // execute & verify
    assertThatRunning(() -> LinkedList.fromArray(array))
      .throwsException()
      .ofType(ArgumentIsNullException.class);
  }

  @Test
  void testCase_fromArray_whenGivenArrayContainsSeveralElements() {
    // setup
    final var antelope = "antelope";
    final var baboon = "baboon";
    final var elephant = "elephant";
    final var lion = "lion";
    final var rhino = "rhino";
    final var zebra = "zebra";
    final var array = new String[] { antelope, baboon, elephant, lion, rhino, zebra };

    // execute
    final var result = LinkedList.fromArray(array);

    // verify
    assertThat(result).containsExactlyInSameOrder(antelope, baboon, elephant, lion, rhino, zebra);
  }

  @Test
  void testCase_fromArray_whenGivenArrayIsEmpty() {
    // setup
    final var array = new String[0];

    // execute
    final var result = LinkedList.fromArray(array);

    // verify
    assertThat(result.isEmpty()).isTrue();
  }

  @Test
  void testCase_fromArray_whenGivenArrayIsNull() {
    // execute & verify
    assertThatRunning(() -> LinkedList.fromArray(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given array is null.");
  }
}
