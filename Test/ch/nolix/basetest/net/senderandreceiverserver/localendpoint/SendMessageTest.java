/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.senderandreceiverserver.localendpoint;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.senderandreceiverserver.LocalEndPoint;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ClosedArgumentException;
import ch.nolix.basetest.net.senderandreceiverserver.MockSlot;

/**
 * @author Silvan Wyss
 */
final class SendMessageTest {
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
}
