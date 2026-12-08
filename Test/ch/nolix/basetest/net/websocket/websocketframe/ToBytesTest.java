/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.websocket.websocketframe;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.websocket.UnsignedByte;
import ch.nolix.base.net.websocket.WebSocketFrame;
import ch.nolix.baseapi.net.websocket.WebSocketFrameOpcodeMeaning;

/**
 * @author Silvan Wyss
 */
final class ToBytesTest {
  @Test
  void testCase_toBytes_whenFinalBitIs0_andOpcodeMeaningIsTextFrame_andMaskBitIs0_andPayloadIsEmpty() {
    // setup
    final var testUnit = //
    WebSocketFrame.withFinBitAndOpCodeAndMaskBitAndPayload(
      false,
      WebSocketFrameOpcodeMeaning.TEXT_FRAME,
      false,
      new byte[] {});

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(2);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("00000001");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("00000000");
  }

  @Test
  void testCase_toBytes_whenFinalBitIs1_andOpcodeMeaningIsTextFrame_andMaskBitIs0_andPayloadIs1000000Bytes() {
    // setup
    final var payload = new byte[1_000_000];
    final var lByte = UnsignedByte.withBits(1, 0, 1, 0, 1, 1, 0, 0).toByte();
    for (var i = 0; i < payload.length; i++) {
      payload[i] = lByte;
    }

    // setup
    final var testUnit = //
    WebSocketFrame.withFinBitAndOpCodeAndMaskBitAndPayload(
      true,
      WebSocketFrameOpcodeMeaning.TEXT_FRAME,
      false,
      payload);

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(1_000_010);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("10000001");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("01111111");
    assertThat(UnsignedByte.fromByte(result[2])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[3])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[4])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[5])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[6])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[7])).hasStringRepresentation("00001111");
    assertThat(UnsignedByte.fromByte(result[8])).hasStringRepresentation("01000010");
    assertThat(UnsignedByte.fromByte(result[9])).hasStringRepresentation("01000000");
    for (var i = 10; i < 1_000_010; i++) {
      assertThat(result[i]).isEqualTo(lByte);
    }
  }

  @Test
  void testCase_toBytes_whenFinalBitIs1_andOpcodeMeaningIsTextFrame_andMaskBitIs0_andPayloadIs4Bytes() {
    // setup
    final var testUnit = //
    WebSocketFrame.withFinBitAndOpCodeAndMaskBitAndPayload(
      true,
      WebSocketFrameOpcodeMeaning.TEXT_FRAME,
      false,
      new byte[] { 0b00000001, 0b00000010, 0b00000011, 0b00000100 });

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(6);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("10000001");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("00000100");
    assertThat(UnsignedByte.fromByte(result[2])).hasStringRepresentation("00000001");
    assertThat(UnsignedByte.fromByte(result[3])).hasStringRepresentation("00000010");
    assertThat(UnsignedByte.fromByte(result[4])).hasStringRepresentation("00000011");
    assertThat(UnsignedByte.fromByte(result[5])).hasStringRepresentation("00000100");
  }

  @Test
  void testCase_toBytes_whenFinalBitIs1_andOpcodeMeaningIsTextFrame_andMaskBitIs0_andPayloadIs65535Bytes() {
    // setup
    final var payload = new byte[65535];
    final var lByte = UnsignedByte.withBits(1, 0, 1, 0, 1, 1, 0, 0).toByte();
    for (var i = 0; i < payload.length; i++) {
      payload[i] = lByte;
    }

    // setup
    final var testUnit = //
    WebSocketFrame.withFinBitAndOpCodeAndMaskBitAndPayload(
      true,
      WebSocketFrameOpcodeMeaning.TEXT_FRAME,
      false,
      payload);

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(65539);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("10000001");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("01111110");
    assertThat(UnsignedByte.fromByte(result[2])).hasStringRepresentation("11111111");
    assertThat(UnsignedByte.fromByte(result[3])).hasStringRepresentation("11111111");
    for (var i = 4; i < 65539; i++) {
      assertThat(result[i]).isEqualTo(lByte);
    }
  }

  @Test
  void testCase_toBytes_whenFinalBitIs1_andOpcodeMeaningIsTextFrame_andMaskBitIs0_andPayloadIs65536Bytes() {
    // setup
    final var payload = new byte[65536];
    final var lByte = UnsignedByte.withBits(1, 0, 1, 0, 1, 1, 0, 0).toByte();
    for (var i = 0; i < payload.length; i++) {
      payload[i] = lByte;
    }

    // setup
    final var testUnit = //
    WebSocketFrame.withFinBitAndOpCodeAndMaskBitAndPayload(
      true,
      WebSocketFrameOpcodeMeaning.TEXT_FRAME,
      false,
      payload);

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(65546);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("10000001");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("01111111");
    assertThat(UnsignedByte.fromByte(result[2])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[3])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[4])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[5])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[6])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[7])).hasStringRepresentation("00000001");
    assertThat(UnsignedByte.fromByte(result[8])).hasStringRepresentation("00000000");
    assertThat(UnsignedByte.fromByte(result[9])).hasStringRepresentation("00000000");
    for (var i = 10; i < 65546; i++) {
      assertThat(result[i]).isEqualTo(lByte);
    }
  }

  @Test
  void testCase_toBytes_whenFinalBitIs1_andOpcodeMeaningIsTextFrame_andMaskBitIs0_andPayloadIsEmpty() {
    // setup
    final var testUnit = //
    WebSocketFrame.withFinBitAndOpCodeAndMaskBitAndPayload(
      true,
      WebSocketFrameOpcodeMeaning.TEXT_FRAME,
      false,
      new byte[] {});

    // execute
    final var result = testUnit.toBytes();

    // verify
    assertThat(result.length).isEqualTo(2);
    assertThat(UnsignedByte.fromByte(result[0])).hasStringRepresentation("10000001");
    assertThat(UnsignedByte.fromByte(result[1])).hasStringRepresentation("00000000");
  }
}
