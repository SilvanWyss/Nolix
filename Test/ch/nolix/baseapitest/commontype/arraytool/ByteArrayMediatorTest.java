/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.commontype.arraytool;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.arraytool.ByteArrayMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class ByteArrayMediatorTest {
  @Test
  void testCase_forByteArray_whenGivenByteArrayIsNull() {
    // execute & verify
    assertThatRunning(() -> ByteArrayMediator.forByteArray(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given byte array is null.");
  }
}
