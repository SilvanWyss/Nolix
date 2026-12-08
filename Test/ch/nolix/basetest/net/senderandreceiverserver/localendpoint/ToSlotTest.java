/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.senderandreceiverserver.localendpoint;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.senderandreceiverserver.LocalEndPoint;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.net.netproperty.ConnectionType;
import ch.nolix.baseapi.net.netproperty.PeerType;
import ch.nolix.baseapi.net.netproperty.SecurityMode;
import ch.nolix.basetest.net.senderandreceiverserver.MockSlot;

/**
 * @author Silvan Wyss
 */
final class ToSlotTest {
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
}
