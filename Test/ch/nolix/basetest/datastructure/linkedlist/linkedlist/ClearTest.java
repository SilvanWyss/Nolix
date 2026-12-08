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
final class ClearTest {
  @Test
  void testCase_clear_whenContainsAny() {
    // setup
    final var testUnit = LinkedList.withElement("x", "xx", "xxx", "xxxx", "xxxxx", "xxxxxx");

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit.isEmpty()).isTrue();
  }

  @Test
  void testCase_clear_whenIsEmpty() {
    // setup
    final var testUnit = LinkedList.createEmpty();

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit.isEmpty()).isTrue();
  }
}
