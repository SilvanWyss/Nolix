/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.withargumentcaptor.withdatabasecaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.withargumentcaptor.WithDatabaseCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class WithDatabaseCaptorTest {
  @Test
  void testCase_getDatabase_whenDoesNotHaveDatabase() {
    // setup
    final var testUnit = new WithDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getDatabase).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
