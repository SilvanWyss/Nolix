/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.websocket.websocketframepayloadlength;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.websocket.WebSocketFramePayloadLength;
import ch.nolix.baseapi.net.websocket.WebSocketFramePayloadLengthType;

/**
 * @author Silvan Wyss
 */
final class GetTypeTest {
  @Test
  void testCase_getType_whenPayloadLengthIs0() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(0);

    // execute
    final var result = testUnit.getType();

    // verify
    assertThat(result).is(WebSocketFramePayloadLengthType.BITS_7);
  }

  @Test
  void testCase_getType_whenPayloadLengthIs125() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(125);

    // execute
    final var result = testUnit.getType();

    // verify
    assertThat(result).is(WebSocketFramePayloadLengthType.BITS_7);
  }

  @Test
  void testCase_getType_whenPayloadLengthIs126() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(126);

    // execute
    final var result = testUnit.getType();

    // verify
    assertThat(result).is(WebSocketFramePayloadLengthType.BITS_16);
  }

  @Test
  void testCase_getType_whenPayloadLengthIs65535() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(65535);

    // execute
    final var result = testUnit.getType();

    // verify
    assertThat(result).is(WebSocketFramePayloadLengthType.BITS_16);
  }

  @Test
  void testCase_getType_whenPayloadLengthIs65536() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(65536);

    // execute
    final var result = testUnit.getType();

    // verify
    assertThat(result).is(WebSocketFramePayloadLengthType.BITS_64);
  }

  @Test
  void testCase_getType_whenPayloadLengthIs9223372036854775807() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(9_223_372_036_854_775_807L);

    // execute
    final var result = testUnit.getType();

    // verify
    assertThat(result).is(WebSocketFramePayloadLengthType.BITS_64);
  }
}
