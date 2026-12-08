/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.senderandreceiverserver.server;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.base.net.senderandreceiverserver.Server;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.baseapi.net.senderandreceiverserver.Slot;

/**
 * @author Silvan Wyss
 */
final class ClearTest {
  @Test
  void testCase_clear_whenContainsAny() {
    // define test parameters
    final var port = 50000;

    try (final var testUnit = Server.forPort(port)) {
      // setup
      FlowController.forCount(5).run(() -> testUnit.addDefaultSlot(Mockito.mock(Slot.class)));

      // setup verification
      assertThat(testUnit.containsAny()).isTrue();

      // execute
      testUnit.clear();

      // verify
      assertThat(testUnit.isEmpty()).isTrue();
    }
  }

  @Test
  void testCase_clear_whenIsEmpty() {
    // define test parameters
    final var port = 50000;

    try (final var testUnit = Server.forPort(port)) {
      // setup verification
      assertThat(testUnit.isEmpty()).isTrue();

      // execute
      testUnit.clear();

      // verify
      assertThat(testUnit.isEmpty()).isTrue();
    }
  }
}
