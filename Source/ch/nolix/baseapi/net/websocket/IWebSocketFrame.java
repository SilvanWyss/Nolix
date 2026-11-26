/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.websocket;

import java.math.BigDecimal;

/**
 * @author Silvan Wyss
 */
public interface IWebSocketFrame {
  /**
   * @return a new pong {@link IWebSocketFrame} for the current
   *         {@link IWebSocketFrame}
   * @throws RuntimeException if the current {@link IWebSocketFrame} is not a ping
   *                          frame
   */
  IWebSocketFrame createPongFrame();

  /**
   * @return the FIN bit of the current {@link IWebSocketFrame}
   */
  boolean getFinBit();

  /**
   * @return the {@link WebSocketFrameType} of the current {@link IWebSocketFrame}
   */
  WebSocketFrameType getFrameType();

  /**
   * @return the length of the current {@link IWebSocketFrame} in bytes
   */
  BigDecimal getLengthInBytes();

  /**
   * @return the mask bit of the current {@link IWebSocketFrame}
   */
  boolean getMaskBit();

  /**
   * @return the length of the mask of the current {@link IWebSocketFrame} in
   *         bytes, 0 if the current {@link IWebSocketFrame} does not mask its
   *         payload
   */
  int getMaskLength();

  /**
   * @return the {@link WebSocketFrameOpcodeMeaning} of the current
   *         {@link IWebSocketFrame}
   */
  WebSocketFrameOpcodeMeaning getOpcodeMeaning();

  /**
   * @return the payload of the current {@link IWebSocketFrame}
   */
  byte[] getPayload();

  /**
   * @return the length of the payload of the current {@link IWebSocketFrame}
   */
  long getPayloadLength();

  /**
   * @return the {@link WebSocketFramePayloadLengthType} of the current
   *         {@link IWebSocketFrame}
   */
  WebSocketFramePayloadLengthType getPayloadLengthType();

  /**
   * @return true if the current {@link IWebSocketFrame} is a control frame, false
   *         otherwise
   */
  boolean isControlFrame();

  /**
   * @return true if the current {@link IWebSocketFrame} is a data frame, false
   *         otherwise
   */
  boolean isDataFrame();

  /**
   * @return true if the current {@link IWebSocketFrame} is a final fragment, false
   *         otherwise
   */
  boolean isFinalFragment();

  /**
   * @return true if the current {@link IWebSocketFrame} is a ping frame, false
   *         otherwise
   */
  boolean isPingFrame();

  /**
   * @return true if the current {@link IWebSocketFrame} is a pong frame, false
   *         otherwise
   */
  boolean isPongFrame();

  /**
   * @return true if the current {@link IWebSocketFrame} masks its payload, false
   *         otherwise
   */
  boolean masksPayload();

  /**
   * @return the bytes of the current {@link IWebSocketFrame}
   */
  byte[] toBytes();
}
