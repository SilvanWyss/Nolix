/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.senderandreceiverserver;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.senderandreceiverserver.LocalEndPoint;
import ch.nolix.base.net.senderandreceiverserver.LocalServer;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ClosedArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.net.netproperty.ConnectionType;
import ch.nolix.baseapi.net.netproperty.PeerType;
import ch.nolix.baseapi.net.netproperty.SecurityMode;

/**
 * @author Silvan Wyss
 */
final class LocalEndPointTest {
  @Test
  void testCase_sendMessage_whenGivenMessageIsNull() {
    // setup
    final var slot = new MockSlot();
    final var testUnit = LocalEndPoint.toSlot(slot);

    // setup verification
    assertThat(slot.getLatestReceivedMessage()).isNull();

    // execute & verify
    assertThatRunning(() -> testUnit.sendMessage(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given message is null.");
    assertThat(slot.getLatestReceivedMessage()).isNull();
  }

  @Test
  void testCase_sendMessage_whenIsClosed() {
    // setup step 1: create slot.
    final var slot = new MockSlot();

    try (final var testUnit = LocalEndPoint.toSlot(slot)) {
      // setup step 2: Closes testUnit.
      testUnit.close(); // NOSONAR: This test case tests the close method.

      // setup verification
      assertThat(testUnit.isClosed()).isTrue();
      assertThat(slot.getLatestReceivedMessage()).isNull();

      // execute & verify
      assertThatRunning(() -> testUnit.sendMessage("my_message"))
        .throwsException()
        .ofType(ClosedArgumentException.class)
        .withMessageThatMatches("The given LocalEndPoint .* is closed.");
    }

    // verify
    assertThat(slot.getLatestReceivedMessage()).isNull();
  }

  @Test
  void testCase_sendMessage_whenSends1Message() {
    // setup
    final var slot = new MockSlot();
    final var testUnit = LocalEndPoint.toSlot(slot);

    // execute 
    testUnit.sendMessage("my_message");

    // verify
    assertThat(slot.getLatestReceivedMessage()).is("my_message");
  }

  @Test
  void testCase_sendMessage_whenSends3Messages() {
    // setup
    final var slot = new MockSlot();
    final var testUnit = LocalEndPoint.toSlot(slot);

    // execute 
    testUnit.sendMessage("my_message1");
    testUnit.sendMessage("my_message2");
    testUnit.sendMessage("my_message3");

    // verify
    assertThat(slot.getLatestReceivedMessage()).is("my_message3");
  }

  @Test
  void testCase_toSlot() {
    // setup
    final var slot = new MockSlot();

    // execute
    final var result = LocalEndPoint.toSlot(slot);

    // verify
    assertThat(result.getConnectionType()).is(ConnectionType.LOCAL);
    assertThat(result.getPeerType()).is(PeerType.FRONTEND);
    assertThat(result.getSecurityMode()).is(SecurityMode.NONE);
  }

  @Test
  void testCase_toSlot_whenGivenSlotIsNull() {
    // execute & verify
    assertThatRunning(() -> LocalEndPoint.toSlot(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given Slot is null.");
  }

  @Test
  void testCase_toTargetSlotOnServer() {
    try (final var server = new LocalServer()) {
      // setup
      final var slot = new MockSlot();
      server.addSlot(slot);

      // setup verification
      assertThat(server.containsDefaultSlot()).isFalse();

      // execute
      final var result = LocalEndPoint.toTargetSlotOnServer(server, slot.getName());

      // verify
      assertThat(result.getCustomTargetSlot()).is(slot.getName());
      assertThat(result.getConnectionType()).is(ConnectionType.LOCAL);
      assertThat(result.getPeerType()).is(PeerType.FRONTEND);
      assertThat(result.getSecurityMode()).is(SecurityMode.NONE);
    }
  }

  @Test
  void testCase_toTargetSlotOnServer_whenGivenTargetSlotIsBlank() {
    try (final var server = new LocalServer()) {
      // execute & verify
      assertThatRunning(() -> LocalEndPoint.toTargetSlotOnServer(server, " "))
        .throwsException()
        .ofType(InvalidArgumentException.class)
        .withMessage("The given custom target slot is blank.");
    }
  }
}
