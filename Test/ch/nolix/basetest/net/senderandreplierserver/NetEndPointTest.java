/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.senderandreplierserver;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.senderandreplierserver.NetEndPoint;
import ch.nolix.base.net.senderandreplierserver.Server;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;

/**
 * @author Silvan Wyss
 */
final class NetEndPointTest {
  @Test
  void testCase_constructor() {
    // define test parameters
    final var port = 50000;

    try (final var server = Server.forPort(50000)) {
      // setup
      server.addDefaultSlot(new MockSlot());

      // execute & verify
      assertThatRunning(
        () -> {
          try (final var _ = NetEndPoint.toLocalMachineAndGivenPortAndDefaultSlot(port)) {
            FlowController.waitForMilliseconds(1);
          }
        })
        .doesNotThrowException();
    }
  }

  @Test
  void testCase_getReplyForMessage() {
    // define test parameters
    final var port = 50000;

    try (final var server = Server.forPort(50000)) {
      // setup
      final var slot = new MockSlot();
      server.addDefaultSlot(slot);

      try (final var testUnit = NetEndPoint.toLocalMachineAndGivenPortAndDefaultSlot(port)) {
        // execute
        final var result = testUnit.getReplyForMessage("message");

        // verify
        assertThat(slot.getLatestReceivedMessage()).isEqualTo("message");
        assertThat(result).isEqualTo(MockSlot.REPLY);
      }
    }
  }
}
