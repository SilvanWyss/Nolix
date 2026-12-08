/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.websocket;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.net.websocket.WebSocketHandShakeRequest;

/**
 * @author Silvan Wyss
 */
final class WebSocketHandShakeRequestTest {
  @Test
  void testCase_getSecWebSocketKey() {
    // setup
    final var lines = LinkedList.withElement("Sec-WebSocket-Key: dGhlIHNhbXBsZSBub25jZQ==");
    final var testUnit = WebSocketHandShakeRequest.fromLines(lines);

    // execute
    final var result = testUnit.getSecWebSocketKey();

    // verify
    assertThat(result).isEqualTo("dGhlIHNhbXBsZSBub25jZQ==");
  }
}
