/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.websocket;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.websocket.UnsignedByte;
import ch.nolix.base.net.websocket.WebSocketFramePayloadLength;
import ch.nolix.baseapi.net.websocket.WebSocketFramePayloadLengthType;

/**
 * @author Silvan Wyss
 */
final class WebSocketFramePayloadLengthTest {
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

  @Test
  void testCase_toBytes_whenPayloadLengthIs125() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(125);

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(1);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("01111101");
  }

  @Test
  void testCase_toBytes_whenPayloadLengthIs126() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(126);

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(2);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("01111110");
  }

  @Test
  void testCase_toBytes_whenPayloadLengthIs65535() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(65535);

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(2);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("11111111");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("11111111");
  }

  @Test
  void testCase_toBytes_whenPayloadLengthIs65536() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(65536);

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(8);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[2])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[3])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[4])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[5])).hasStringRepresentation("00000001");
    assertThat(UnsignedByte.fromByte(result[6])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[7])).hasStringRepresentation("00000000");
  }

  @Test
  void testCase_toBytes_whenPayloadLengthIs9223372036854775807() {
    // setup
    final var testUnit = new WebSocketFramePayloadLength(9_223_372_036_854_775_807L);

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(8);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("01111111");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("11111111");
    assertThat(UnsignedByte.fromByte(result[2])).hasStringRepresentation("11111111");
    assertThat(UnsignedByte.fromByte(result[3])).hasStringRepresentation("11111111");
    assertThat(UnsignedByte.fromByte(result[4])).hasStringRepresentation("11111111");
    assertThat(UnsignedByte.fromByte(result[5])).hasStringRepresentation("11111111");
    assertThat(UnsignedByte.fromByte(result[6])).hasStringRepresentation("11111111");
    assertThat(UnsignedByte.fromByte(result[7])).hasStringRepresentation("11111111");
  }
}
