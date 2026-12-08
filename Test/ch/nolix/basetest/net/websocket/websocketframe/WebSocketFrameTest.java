/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.websocket.websocketframe;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.io.IOException;
import java.io.InputStream;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.websocket.UnsignedByte;
import ch.nolix.base.net.websocket.WebSocketFrame;
import ch.nolix.baseapi.net.websocket.WebSocketFrameOpcodeMeaning;

/**
 * @author Silvan Wyss
 */
final class WebSocketFrameTest {
  @Test
  void testCase_constructor_whenFinalBitIs1_andOpcodeMeaningIsTextFrame_andMaskBitIs0_andPayloadIs4Bytes() {
    // setup
    final var bytes = //
    new byte[] {
    UnsignedByte.withBits(1, 0, 0, 0, 0, 0, 0, 1).toByte(),
    UnsignedByte.withBits(0, 0, 0, 0, 0, 0, 1, 0).toByte(),
    UnsignedByte.withBits(0, 0, 0, 1, 0, 0, 0, 0).toByte(),
    UnsignedByte.withBits(0, 0, 1, 0, 0, 0, 0, 0).toByte(),
    };

    // setup
    final var inputStream = new InputStream() {
      private int counter;

      @Override
      public int read() throws IOException {
        // The mask 0xFF makes a byte unsigned.
        final var lByte = 0xFF & bytes[counter];

        counter++;

        return lByte;
      }
    };
    final var webSocketFrame = WebSocketFrame.fromInputStream(inputStream);

    // execute
    final var resultFinBit = webSocketFrame.getFinBit();
    final var resultMaskBit = webSocketFrame.getMaskBit();
    final var resultOpcode = webSocketFrame.getOpcodeMeaning();
    final var resultPayload = webSocketFrame.getPayload();

    // verify
    assertThat(resultFinBit).isTrue();
    assertThat(resultMaskBit).isFalse();
    assertThat(resultOpcode).isEqualTo(WebSocketFrameOpcodeMeaning.TEXT_FRAME);
    assertThat(resultPayload.length).isEqualTo(2);
    assertThat(UnsignedByte.fromByte(resultPayload[0])).hasStringRepresentation("00010000");
    assertThat(UnsignedByte.fromByte(resultPayload[1])).hasStringRepresentation("00100000");
  }
}
