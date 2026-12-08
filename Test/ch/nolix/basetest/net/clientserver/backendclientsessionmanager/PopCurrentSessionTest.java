/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.clientserver.backendclientsessionmanager;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.clientserver.BackendClientSessionManager;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.basetest.net.clientserver.MockBackendClient;
import ch.nolix.basetest.net.clientserver.MockBackendClientSession;

/**
 * @author Silvan Wyss
 */
final class PopCurrentSessionTest {
  @Test
  void testCase_popCurrentSession_whenContains1Session() {
    // setup
    final var mockBackendClient = new MockBackendClient();
    final var mockBackendClientSession = new MockBackendClientSession();
    final var testUnit = BackendClientSessionManager.forClient(mockBackendClient);
    testUnit.pushSession(mockBackendClientSession);

    // execute
    testUnit.popCurrentSession();

    // verify
    assertThat(testUnit.getSessionStackSize()).isEqualTo(0);
    assertThat(testUnit.containsPreviousSession()).isFalse();
    assertThat(testUnit.containsCurrentSession()).isFalse();
    assertThat(testUnit.containsNextSession()).isFalse();
  }

  @Test
  void testCase_popCurrentSession_whenDoesNotContainSession() {
    // setup
    final var mockBackendClient = new MockBackendClient();
    final var testUnit = BackendClientSessionManager.forClient(mockBackendClient);

    // execute & verify
    assertThatRunning(testUnit::popCurrentSession).throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
