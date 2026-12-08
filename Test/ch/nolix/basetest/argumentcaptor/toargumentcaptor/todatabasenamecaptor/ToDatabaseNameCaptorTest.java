/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.toargumentcaptor.todatabasenamecaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.toargumentcaptor.ToDatabaseCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ToDatabaseNameCaptorTest {
  @Test
  void testCase_getDatabase_whenDoesNotHaveDatabaseName() {
    // setup
    final var testUnit = new ToDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getDatabase).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
