/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.executoranddataproviderserver;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.net.executoranddataproviderserver.NetEndPoint;
import ch.nolix.base.net.executoranddataproviderserver.Server;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;

/**
 * @author Silvan Wyss
 */
final class NetEndPointTest {
  @Test
  void testCase_constructor() {
    // define test parameters
    final var port = 50000;

    try (final var server = Server.forPort(port)) {
      // setup
      server.addDefaultSlot(new TestSlot());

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
  void testCase_getDataForRequest() {
    // define test parameters
    final var port = 50000;

    try (final var server = Server.forPort(port)) {
      // setup
      final var slot = new TestSlot();
      server.addDefaultSlot(slot);

      try (final var testUnit = NetEndPoint.toLocalMachineAndGivenPortAndDefaultSlot(port)) {
        // execute
        final var result = testUnit.getDataForRequest(ImmutableChainedNode.fromString("test_request"));

        // verify
        assertThat(slot.getLatestCreatedReceivingDataProviderController().getLatestReceivedRequest())
          .hasStringRepresentation("test_request");
        assertThat(result).isEqualTo(ImmutableNode.withHeader("test_data"));
      }
    }
  }

  @Test
  void testCase_runCommand() {
    // define test parameters
    final var port = 50000;

    try (final var server = Server.forPort(port)) {
      // setup
      final var slot = new TestSlot();
      server.addDefaultSlot(slot);

      try (final var testUnit = NetEndPoint.toLocalMachineAndGivenPortAndDefaultSlot(port)) {
        // execute
        testUnit.runCommand(ImmutableChainedNode.fromString("test_command"));

        // verify
        assertThat(slot.getLatestCreatedReceivingDataProviderController().getLatestReceivedCommand())
          .hasStringRepresentation("test_command");
      }
    }
  }
}
