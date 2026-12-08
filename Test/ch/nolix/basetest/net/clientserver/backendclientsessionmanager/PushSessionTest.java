/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.clientserver.backendclientsessionmanager;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.clientserver.BackendClientSessionManager;
import ch.nolix.basetest.net.clientserver.MockBackendClient;
import ch.nolix.basetest.net.clientserver.MockBackendClientSession;

/**
 * @author Silvan Wyss
 */
final class PushSessionTest {
  @Test
  void testCase_pushSession_whenContains1Session() {
    // setup
    final var mockBackendClient = new MockBackendClient();
    final var mockBackendClientSession1 = new MockBackendClientSession();
    final var mockBackendClientSession2 = new MockBackendClientSession();
    final var testUnit = BackendClientSessionManager.forClient(mockBackendClient);
    testUnit.pushSession(mockBackendClientSession1);

    // execute
    testUnit.pushSession(mockBackendClientSession2);

    // verify
    assertThat(testUnit.getSessionStackSize()).isEqualTo(2);
    assertThat(testUnit.containsPreviousSession()).isTrue();
    assertThat(testUnit.containsCurrentSession()).isTrue();
    assertThat(testUnit.containsNextSession()).isFalse();
    assertThat(testUnit.getStoredCurrentSession()).is(mockBackendClientSession2);
  }

  @Test
  void testCase_pushSession_whenDoesNotContainSession() {
    // setup
    final var mockBackendClient = new MockBackendClient();
    final var mockBackendClientSession = new MockBackendClientSession();
    final var testUnit = BackendClientSessionManager.forClient(mockBackendClient);

    // execute
    testUnit.pushSession(mockBackendClientSession);

    // verify
    assertThat(testUnit.getSessionStackSize()).isEqualTo(1);
    assertThat(testUnit.containsPreviousSession()).isFalse();
    assertThat(testUnit.containsCurrentSession()).isTrue();
    assertThat(testUnit.containsNextSession()).isFalse();
    assertThat(testUnit.getStoredCurrentSession()).is(mockBackendClientSession);
  }
}
