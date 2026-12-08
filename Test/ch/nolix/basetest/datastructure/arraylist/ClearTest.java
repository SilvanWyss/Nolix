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
final class ClearTest {
  @Test
  void testCase_clear_whenContainsAny() {
    // setup
    final var testUnit = ArrayList.withElements("antelope", "baboon", "elephant", "lion", "rhino", "zebra");

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit).isEmpty();
  }

  @Test
  void testCase_clear_whenIsEmpty() {
    // setup
    final ArrayList<String> testUnit = ArrayList.createEmpty();

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit).isEmpty();
  }
}
