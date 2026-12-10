/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.websocket;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

import ch.nolix.base.commontype.arraytool.ArrayTool;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnsupportedCaseException;
import ch.nolix.baseapi.net.websocket.IWebSocketFrame;
import ch.nolix.baseapi.net.websocket.WebSocketFrameOpcodeMeaning;
import ch.nolix.baseapi.net.websocket.WebSocketFramePayloadLengthType;
import ch.nolix.baseapi.net.websocket.WebSocketFrameType;

/**
 * @author Silvan Wyss
 */
public final class WebSocketFrame implements IWebSocketFrame {
  private static final int MASK_LENGTH_IN_BYTES = 4;

  private static final ArrayTool ARRAY_TOOL = new ArrayTool();

  private final WebSocketFrameFirstWord firstNibble;

  private final WebSocketFramePayloadLength payloadLength;

  private final byte[] payload;

  private final byte[] maskingKey;

  /**
   * Creates a new {@link WebSocketFrame} with the given mFinBit, opcode, maskBit
   * and payload.
   * 
   * @param mFinBit
   * @param opcode
   * @param maskBit
   * @param payload
   */
  private WebSocketFrame(
    final boolean mFinBit,
    final WebSocketFrameOpcodeMeaning opcode,
    final boolean maskBit,
    final byte[] payload) {
    Validator.assertThat(payload).thatIsNamed("payload").isNotNull();

    firstNibble = //
    WebSocketFrameFirstWord.withFinBitAndOpCodeMeaningAndMaskBitAndPayloadLength(
      mFinBit,
      opcode,
      maskBit,
      payload.length);

    payloadLength = new WebSocketFramePayloadLength(payload.length);
    this.payload = payload; // NOSONAR: A WebSocketFrame operates on the original instance.
    maskingKey = null;
  }

  /**
   * Creates a new {@link WebSocketFrame} with the given mFinBit, opcode, maskBit
   * and payload.
   * 
   * @param mFinBit
   * @param opcode
   * @param maskBit
   * @param payload
   */
  private WebSocketFrame(
    final boolean mFinBit,
    final WebSocketFrameOpcodeMeaning opcode,
    final boolean maskBit,
    final String payload) {
    this(mFinBit, opcode, maskBit, payload.getBytes(StandardCharsets.UTF_8));
  }

  /**
   * Creates a new {@link WebSocketFrame} with the given inputStream.
   * 
   * @param inputStream
   */
  private WebSocketFrame(final InputStream inputStream) {
    try {
      firstNibble = WebSocketFrameFirstWord.fromBytes(inputStream.readNBytes(2));
      payloadLength = calculatePayloadLength(inputStream);

      if (getMaskBit()) {
        maskingKey = inputStream.readNBytes(MASK_LENGTH_IN_BYTES);
      } else {
        maskingKey = null;
      }

      if (payloadLength.getValue() > Integer.MAX_VALUE) {
        throw UnsupportedCaseException.forCase("The payload is longer than " + Integer.MAX_VALUE + ".");
      }

      payload = inputStream.readNBytes((int) getPayloadLength());

      if (maskingKey != null) {
        for (var i = 0; i < payload.length; i++) {
          payload[i] = ((byte) (payload[i] ^ maskingKey[i & 0x3]));
        }
      }
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * @param pingFrame
   * @return a new pong {@link WebSocketFrame} for the given pingFrame
   * @throws RuntimeException if the given pingFrame is not a ping frame
   */
  public static WebSocketFrame createPongFrameFor(final WebSocketFrame pingFrame) {
    if (!pingFrame.isPingFrame()) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        pingFrame,
        "ping frame",
        "is actually not a ping frame");
    }

    return new WebSocketFrame(true, WebSocketFrameOpcodeMeaning.PONG, false, pingFrame.getPayload());
  }

  /**
   * @param inputStream
   * @return a new {@link WebSocketFrame} read from the given inputStream
   */
  public static WebSocketFrame fromInputStream(final InputStream inputStream) {
    return new WebSocketFrame(inputStream);
  }

  /**
   * @param finBit
   * @param opCode
   * @param maskBit
   * @param payload
   * @return a new {@link WebSocketFrame} with the given finBit, opCode, maskBit
   *         and payload
   */
  public static WebSocketFrame withFinBitAndOpCodeAndMaskBitAndPayload(
    final boolean finBit,
    final WebSocketFrameOpcodeMeaning opCode,
    final boolean maskBit,
    final byte[] payload) {
    return new WebSocketFrame(finBit, opCode, maskBit, payload);
  }

  /**
   * @param mFinBit
   * @param opcode
   * @param maskBit
   * @param payload
   * @return a new {@link WebSocketFrame} with the given mFinBit, opcode, maskBit
   *         and payload
   */
  public static WebSocketFrame withFinBitAndOpCodeAndMaskBitAndPayload(
    final boolean mFinBit,
    final WebSocketFrameOpcodeMeaning opcode,
    final boolean maskBit,
    final String payload) {
    return new WebSocketFrame(mFinBit, opcode, maskBit, payload);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IWebSocketFrame createPongFrame() {
    if (!isPingFrame()) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "is not a ping frame");
    }

    return new WebSocketFrame(true, WebSocketFrameOpcodeMeaning.PONG, false, payload);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean getFinBit() { // NOSONAR: This method returns a bit as a boolean.
    return firstNibble.getFinBit();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public WebSocketFrameType getFrameType() {
    if (isControlFrame()) {
      return WebSocketFrameType.CONTROL_FRAME;
    }

    if (isDataFrame()) {
      return WebSocketFrameType.DATA_FRAME;
    }

    throw InvalidArgumentException.forArgument(this);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public BigDecimal getLengthInBytes() {
    var byteRepresentationLength = BigDecimal.valueOf(2);

    switch (getPayloadLengthType()) {
      case BITS_16:
        byteRepresentationLength = byteRepresentationLength.add(BigDecimal.valueOf(2));
        break;
      case BITS_64:
        byteRepresentationLength = byteRepresentationLength.add(BigDecimal.valueOf(8));
        break;
      default:
    }

    if (masksPayload()) {
      byteRepresentationLength = byteRepresentationLength.add(BigDecimal.valueOf(MASK_LENGTH_IN_BYTES));
    }

    byteRepresentationLength = byteRepresentationLength.add(BigDecimal.valueOf(getPayloadLength()));

    return byteRepresentationLength;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean getMaskBit() { // NOSONAR: This method returns a bit as a boolean.
    return firstNibble.getMaskBit();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getMaskLength() {
    if (masksPayload()) {
      return MASK_LENGTH_IN_BYTES;
    }

    return 0;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public WebSocketFrameOpcodeMeaning getOpcodeMeaning() {
    return firstNibble.getOpcodeMeaning();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public byte[] getPayload() {
    return payload; // NOSONAR: A WebSocketFrame returns the original instance.
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public long getPayloadLength() {
    return payloadLength.getValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public WebSocketFramePayloadLengthType getPayloadLengthType() {
    return firstNibble.getPayloadLengthType();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isControlFrame() {
    return //
    switch (getOpcodeMeaning()) {
      case CONNECTION_CLOSE, PING, PONG ->
        true;
      default ->
        false;
    };
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isDataFrame() {
    return //
    switch (getOpcodeMeaning()) {
      case TEXT_FRAME, BINARY_FRAME ->
        true;
      default ->
        false;
    };
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isFinalFragment() {
    return getFinBit();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isPingFrame() {
    return getOpcodeMeaning() == WebSocketFrameOpcodeMeaning.PING;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isPongFrame() {
    return getOpcodeMeaning() == WebSocketFrameOpcodeMeaning.PONG;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean masksPayload() {
    return getMaskBit();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public byte[] toBytes() {
    final var bytes = new byte[getLengthInBytes().intValue()];

    bytes[0] = firstNibble.getByte1();
    bytes[1] = firstNibble.getByte2();

    var i = 2;
    final var payloadLengthBytes = payloadLength.toBytes();
    final var payloadLengthType = getPayloadLengthType();

    switch (payloadLengthType) {
      case BITS_7:
        break;
      case BITS_16:

        bytes[2] = payloadLengthBytes[0];
        bytes[3] = payloadLengthBytes[1];

        i += 2;

        break;
      case BITS_64:

        WebSocketFrameHelper.writePayloadLengthIntoBytesWhenPayloadLengthTypeIsBits64(bytes, payloadLengthBytes);

        i += 8;

        break;
      default:
        throw InvalidArgumentException.forArgument(payloadLengthType);
    }

    if (firstNibble.getMaskBit()) {
      i = ARRAY_TOOL.onArray(bytes).fromIndex(i).write(maskingKey).andGetNextIndex();
    }

    if (payload.length > 0) {
      ARRAY_TOOL.onArray(bytes).fromIndex(i).write(payload);
    }

    return bytes;
  }

  /**
   * @param inputStream
   * @return the payload length of the current {@link WebSocketFrame}
   * @throws IOException if an error occurs while reading from the given
   *                     inputStream
   */
  private WebSocketFramePayloadLength calculatePayloadLength(final InputStream inputStream) throws IOException {
    return //
    switch (getPayloadLengthType()) {
      case BITS_7 ->
        calculatePayloadLengthWhenPayloadLengthIs7Bits();
      case BITS_16 ->
        WebSocketFrameHelper.calculatePayloadLengthWhenPayloadLengthIs16Bits(inputStream);
      case BITS_64 ->
        WebSocketFrameHelper.calculatePayloadLengthWhenPayloadLengthIs64Bits(inputStream);
      default ->
        throw InvalidArgumentException.forArgument(getPayloadLengthType());
    };
  }

  /**
   * @return the payload length of the current {@link WebSocketFrame} for the case
   *         that the payload length is 7 bits
   */
  private WebSocketFramePayloadLength calculatePayloadLengthWhenPayloadLengthIs7Bits() {
    return new WebSocketFramePayloadLength(firstNibble.get7BitsPayloadLength());
  }
}
