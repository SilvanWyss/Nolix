/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.linkedlist.linkedlist;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.linkedlist.LinkedList;

/**
 * @author Silvan Wyss
 */
final class ToStringTest {
  @Test
  void testCase_toString() {
    // setup
    final var testUnit = LinkedList.withElement("elephant", "jaguar", "lion", "python", "shark", "zebra");

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("elephant,jaguar,lion,python,shark,zebra");
  }

  @Test
  void testCase_toString_whenIsEmpty() {
    // setup
    final var testUnit = LinkedList.createEmpty();

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("");
  }
}
