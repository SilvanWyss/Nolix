/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.senderandreceiverserver.server;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.senderandreceiverserver.Server;
import ch.nolix.baseapi.net.netproperty.SecurityMode;
import ch.nolix.basetest.net.senderandreceiverserver.MockSlot;

/**
 * @author Silvan Wyss
 */
final class ServerTest {
  @Test
  void testCase_addDefaultSlot() {
    // define test parameters
    final var port = 50000;

    // setup
    final var mockSlot = new MockSlot();

    try (final var testUnit = Server.forPort(port)) {
      // execute
      testUnit.addDefaultSlot(mockSlot);

      // verify
      assertThat(testUnit.containsAny()).isTrue();
      assertThat(testUnit.containsDefaultSlot());
    }
  }

  @Test
  void testCase_close() {
    // define test parameters
    final var port = 50000;

    // setup
    try (final var testUnit = Server.forPort(port)) {
      // execute
      testUnit.close(); // NOSONAR: This test case tests the close method.

      // verify
      assertThat(testUnit.isClosed()).isTrue();
    }
  }

  @Test
  void testCase_forHttpPort() {
    try (final var result = Server.forHttpPort()) {
      // verify
      assertThat(result.getPort()).isEqualTo(80);
      assertThat(result.getSecurityMode()).is(SecurityMode.NONE);
      assertThat(result.getInitialHttpMessage()).is(Server.DEFAULT_INITIAL_HTTP_MESSAGE);
      assertThat(result.isOpen()).isTrue();
      assertThat(result.isEmpty()).isTrue();
      assertThat(result.containsDefaultSlot()).isFalse();
    }
  }

  @Test
  void testCase_forPort() {
    // define test parameters
    final var port = 50000;

    try (final var result = Server.forPort(port)) {
      // verify
      assertThat(result.getPort()).isEqualTo(port);
      assertThat(result.getSecurityMode()).is(SecurityMode.NONE);
      assertThat(result.getInitialHttpMessage()).is(Server.DEFAULT_INITIAL_HTTP_MESSAGE);
      assertThat(result.isOpen());
      assertThat(result.isEmpty()).isTrue();
      assertThat(result.containsDefaultSlot()).isFalse();
    }
  }
}
