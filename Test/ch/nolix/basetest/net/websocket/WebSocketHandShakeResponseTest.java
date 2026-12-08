/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.websocket;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.websocket.WebSocketHandShakeResponse;

/**
 * @author Silvan Wyss
 */
final class WebSocketHandShakeResponseTest {
  @Test
  void testCase_getSecWebSocketAccept() {
    // define test parameters
    final var secWebSocketKey = "dGhlIHNhbXBsZSBub25jZQ==";
    final var expectedSecWebSocketAccept = "s3pPLMBiTxaQ9kYGzzhZRbK+xOo=";

    // setup
    final var webSocketHandShakeResponse = WebSocketHandShakeResponse.withSecWebSocketKey(secWebSocketKey);

    // execute
    final var secWebSocketAccept = webSocketHandShakeResponse.getSecWebSocketAccept();

    // verify
    assertThat(secWebSocketAccept).isEqualTo(expectedSecWebSocketAccept);
  }

  @Test
  void testCase_getSecWebSocketAccept_2() {
    // define test parameters
    final var secWebSocketKey = "xqBt3ImNzJbYqRINxEFlkg==";
    final var expectedSecWebSocketAccept = "K7DJLdLooIwIG/MOpvWFB3y3FE8=";

    // setup
    final var webSocketHandShakeResponse = WebSocketHandShakeResponse.withSecWebSocketKey(secWebSocketKey);

    // execute
    final var secWebSocketAccept = webSocketHandShakeResponse.getSecWebSocketAccept();

    // verify
    assertThat(secWebSocketAccept).isEqualTo(expectedSecWebSocketAccept);
  }
}
