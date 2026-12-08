/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.arraytool.arrayiteratortest;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.arraytool.ArrayIterator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class ForArrayTest {
  @Test
  void testCase_forArray_whenGivenArrayIsNull() {
    // execute & verify
    assertThatRunning(() -> ArrayIterator.forArray(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given array is null.");
  }
}
