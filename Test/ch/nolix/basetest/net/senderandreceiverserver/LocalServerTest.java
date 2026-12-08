/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.senderandreceiverserver;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.senderandreceiverserver.LocalServer;
import ch.nolix.baseapi.net.netproperty.SecurityMode;

/**
 * @author Silvan Wyss
 */
final class LocalServerTest {
  @Test
  void testCase_constructor() {
    try (final var server = new LocalServer()) {
      // verify
      assertThat(server.getSecurityMode()).is(SecurityMode.NONE);
      assertThat(server.isOpen());
      assertThat(server.isEmpty());
      assertThat(server.containsDefaultSlot()).isFalse();
    }
  }
}
