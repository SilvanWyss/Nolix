/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.arraylist;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.arraylist.ArrayList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;

/**
 * @author Silvan Wyss
 */
final class WithInitialCapacityTest {
  @Test
  void testCase_withInitialCapacity() {
    // execute
    final var result = ArrayList.withInitialCapacity(10);

    // verify
    assertThat(result).isEmpty();
  }

  @Test
  void testCase_withInitialCapacity_whenGivenInitialCapacityIsNegative() {
    // execute & verify
    assertThatRunning(() -> ArrayList.withInitialCapacity(-1))
      .throwsException()
      .ofType(NegativeArgumentException.class)
      .withMessage("The given initial capacity '-1' is negative.");
  }
}
