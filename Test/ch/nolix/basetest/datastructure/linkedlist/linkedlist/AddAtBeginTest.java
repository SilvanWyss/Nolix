/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.linkedlist.linkedlist;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class AddAtBeginTest {
  @Test
  void testCase_addAtBegin_forArray_whenContainsSeveralElementsAndSeveralElementsAreGiven() {
    // setup
    final var antelope = "antelope";
    final var baboon = "baboon";
    final var elephant = "elephant";
    final var lion = "lion";
    final var rhino = "rhino";
    final var zebra = "zebra";
    final var array = new String[] { antelope, baboon, elephant };
    final var testUnit = LinkedList.withElement(lion, rhino, zebra);

    // execute
    testUnit.addAtBegin(array);

    // verify
    assertThat(testUnit).containsExactlyInSameOrder(antelope, baboon, elephant, lion, rhino, zebra);
  }

  @Test
  void testCase_addAtBegin_forArray_whenGivenArrayIsNull() {
    // setup
    final String[] array = null;
    final LinkedList<String> testUnit = LinkedList.createEmpty();

    // execute & verify
    assertThatRunning(() -> testUnit.addAtBegin(array)).throwsException();
  }

  @Test
  void testCase_addAtBegin_forIterable() {
    // setup
    final var antelope = "antelope";
    final var baboon = "baboon";
    final var elephant = "elephant";
    final var lion = "lion";
    final var rhino = "rhino";
    final var zebra = "zebra";
    final var testUnit = LinkedList.withElement(lion, rhino, zebra);
    final var list = LinkedList.withElement(antelope, baboon, elephant);

    // execute
    testUnit.addAtBegin(list);

    // verify
    assertThat(testUnit).containsExactlyInSameOrder(antelope, baboon, elephant, lion, rhino, zebra);
  }

  @Test
  void testCase_addAtBegin_forIterable_whenGivenElementIsNull() {
    // setup
    final var testUnit = LinkedList.createEmpty();
    final Iterable<String> element = null;

    // execute & verify
    assertThatRunning(() -> testUnit.addAtBegin(element))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given elements is null.");
  }

  @Test
  void testCase_addAtBegin_forIterable_whenGivenListIsEmpty() {
    // setup
    final var rhino = "rhino";
    final var zebra = "zebra";
    final var testUnit = LinkedList.withElement(rhino, zebra);
    final ILinkedList<String> list = LinkedList.createEmpty();

    // execute
    testUnit.addAtBegin(list);

    // verify
    assertThat(testUnit).containsExactlyInSameOrder(rhino, zebra);
  }

  @Test
  void testCase_addAtBegin_forIterable_whenIsEmpty() {
    // setup
    final var elephant = "elephant";
    final var lion = "lion";
    final ILinkedList<String> testUnit = LinkedList.createEmpty();
    final var list = LinkedList.withElement(elephant, lion);

    // execute
    testUnit.addAtBegin(list);

    // verify
    assertThat(testUnit).containsExactlyInSameOrder(elephant, lion);
  }

  @Test
  void testCase_addAtBegin_whenContainsSeveralElements() {
    // setup
    final var elephant = "elephant";
    final var lion = "lion";
    final var rhino = "rhino";
    final var zebra = "zebra";
    final var testUnit = LinkedList.withElement(lion, rhino, zebra);

    // execute
    testUnit.addAtBegin(elephant);

    // verify
    assertThat(testUnit).containsExactlyInSameOrder(elephant, lion, rhino, zebra);
  }

  @Test
  void testCase_addAtBegin_whenContainsSeveralElementsAndSeveralElementsAreGiven() {
    // setup
    final var antelope = "antelope";
    final var baboon = "baboon";
    final var elephant = "elephant";
    final var lion = "lion";
    final var rhino = "rhino";
    final var zebra = "zebra";
    final var testUnit = LinkedList.withElement(lion, rhino, zebra);

    // execute
    testUnit.addAtBegin(antelope, baboon, elephant);

    // verify
    assertThat(testUnit).containsExactlyInSameOrder(antelope, baboon, elephant, lion, rhino, zebra);
  }

  @Test
  void testCase_addAtBegin_whenGivenElementIsNull() {
    // setup
    final String element = null;
    final var testUnit = LinkedList.createEmpty();

    // execute & verify
    assertThatRunning(() -> testUnit.addAtBegin(element))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given element is null.");
  }

  @Test
  void testCase_addAtBegin_whenIsEmpty() {
    // setup
    final var elephant = "elephant";
    final var testUnit = LinkedList.createEmpty();

    // execute
    testUnit.addAtBegin(elephant);

    // verify
    assertThat(testUnit).containsExactlyInSameOrder(elephant);
  }
}
