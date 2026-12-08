/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.clientserver.backendclientsessionmanager;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.clientserver.BackendClientSessionManager;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.basetest.net.clientserver.MockBackendClient;

/**
 * @author Silvan Wyss
 */
final class ForClientTest {
  @Test
  void testCase_forClient() {
    // setup
    final var mockBackendClient = new MockBackendClient();

    // execute
    final var testUnit = BackendClientSessionManager.forClient(mockBackendClient);

    // verify
    assertThat(testUnit.getSessionStackSize()).isEqualTo(0);
    assertThat(testUnit.containsPreviousSession()).isFalse();
    assertThat(testUnit.containsCurrentSession()).isFalse();
    assertThat(testUnit.containsNextSession()).isFalse();
  }

  @Test
  void testCase_forClient_whenGivenClientIsNull() {
    // execute & verify
    assertThatRunning(() -> BackendClientSessionManager.forClient(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given parent client is null.");
  }
}
