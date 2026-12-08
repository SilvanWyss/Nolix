/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.senderandreceiverserver.localendpoint;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.senderandreceiverserver.LocalEndPoint;
import ch.nolix.base.net.senderandreceiverserver.LocalServer;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.net.netproperty.ConnectionType;
import ch.nolix.baseapi.net.netproperty.PeerType;
import ch.nolix.baseapi.net.netproperty.SecurityMode;
import ch.nolix.basetest.net.senderandreceiverserver.MockSlot;

/**
 * @author Silvan Wyss
 */
final class ToTargetSlotOnServerTest {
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
