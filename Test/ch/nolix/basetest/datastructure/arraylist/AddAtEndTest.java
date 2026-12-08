/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.arraylist;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.arraylist.ArrayList;

/**
 * @author Silvan Wyss
 */
final class AddAtEndTest {
  @Test
  void testCase_addAtEnd_whenDoesNotHaveAvailableCapacity() {
    // setup
    final var elements = new String[] { "antelope", "baboon", "elephant", "lion", "rhino", "zebra" };
    final var testUnit = ArrayList.withInitialCapacity(5);

    // execute
    testUnit.addAtEnd(elements);

    // verify
    assertThat(testUnit).containsAll(elements);
  }

  @Test
  void testCase_addAtEnd_whenHasAvailableCapacity() {
    // setup
    final var elements = new String[] {};
    final var testUnit = ArrayList.withInitialCapacity(10);

    // execute
    testUnit.addAtEnd(elements);

    // verify
    assertThat(testUnit).containsAll(elements);
  }
}
