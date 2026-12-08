/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.clientserver;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.clientserver.BackendClientSessionManager;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class BackendClientSessionManagerTest {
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
    assertThatRunning(testUnit::popCurrentSession).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }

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
