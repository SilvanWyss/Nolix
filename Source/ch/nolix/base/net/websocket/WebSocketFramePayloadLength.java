/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.websocket;

import java.math.BigInteger;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.net.websocket.WebSocketFramePayloadLengthType;

public record WebSocketFramePayloadLength(long value) {
  /**
   * Creates a new {@link WebSocketFramePayloadLength} with the given value.
   * 
   * @param value
   */
  public WebSocketFramePayloadLength(final long value) { // NOSONAR: This constructor does more than the default one.
    Validator.assertThat(value).thatIsNamed(LowerCaseVariableNameCatalog.VALUE).isNotNegative();

    this.value = value;
  }

  /**
   * @return the {@link WebSocketFramePayloadLengthType} of the current
   *         {@link WebSocketFramePayloadLength}
   */
  public WebSocketFramePayloadLengthType getType() {
    return WebSocketFramePayloadLengthType.fromPayloadLength(value);
  }

  /**
   * @return the value of the current {@link WebSocketFramePayloadLength}
   */
  public long getValue() {
    return value;
  }

  /**
   * @return the bytes of the current {@link WebSocketFramePayloadLength}
   */
  public byte[] toBytes() {
    return //
    switch (getType()) {
      case BITS_7 ->
        toBytesWhen7Bits();
      case BITS_16 ->
        toBytesWhen16Bits();
      case BITS_64 ->
        toBytesWhen64Bits();
      default ->
        throw InvalidArgumentException.forArgument(this);
    };
  }

  /**
   * @return the bytes of the current {@link WebSocketFramePayloadLength} for the
   *         case that it is 16 bits
   */
  private byte[] toBytesWhen16Bits() {
    final var byteArray = BigInteger.valueOf(value).toByteArray();

    if (byteArray.length == 1) {
      return new byte[] { 0b00000000, byteArray[0] };
    }

    if (byteArray.length == 2) {
      return byteArray;
    }

    return new byte[] { byteArray[1], byteArray[2] };
  }

  /**
   * @return the bytes of the current {@link WebSocketFramePayloadLength} for the
   *         case that it is 64 bits
   */
  private byte[] toBytesWhen64Bits() {
    final var byteArray = BigInteger.valueOf(value).toByteArray();

    final var result = new byte[8];

    for (var i = 0; i < byteArray.length; i++) {
      result[result.length - byteArray.length + i] = byteArray[i];
    }

    return result;
  }

  /**
   * @return the bytes of the current {@link WebSocketFramePayloadLength} for the
   *         case that it is 7 bits
   */
  private byte[] toBytesWhen7Bits() {
    final var byteArray = BigInteger.valueOf(value).toByteArray();

    return new byte[] { byteArray[0] };
  }
}
