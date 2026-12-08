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
final class GetCopyMethodTest {
  @Test
  void testCase_getCopy_whenContainsAny() {
    // setup
    final var antelope = "antelope";
    final var baboon = "baboon";
    final var elephant = "elephant";
    final var lion = "lion";
    final var rhino = "rhino";
    final var zebra = "zebra";
    final var testUnit = LinkedList.withElement(antelope, baboon, elephant, lion, rhino, zebra);

    // execute
    final var result = testUnit.getCopy();

    // verify
    assertThat(result).containsExactlyInSameOrder(antelope, baboon, elephant, lion, rhino, zebra);
  }

  @Test
  void testCase_getCopy_whenIsEmpty() {
    // setup
    final var testUnit = LinkedList.createEmpty();

    // execute
    final var result = testUnit.getCopy();

    // verify
    assertThat(result.isEmpty()).isTrue();
  }
}
