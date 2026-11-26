/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.websocket;

/**
 * @author Silvan Wyss
 */
public interface IWebSocketHandShakeRequest {
  /**
   * @return the Sec-WebSocket-Key of the current
   *         {@link IWebSocketHandShakeRequest}
   */
  String getSecWebSocketKey();

  /**
   * @return a new {@link IWebSocketHandShakeResponse} for the current
   *         {@link IWebSocketHandShakeRequest}
   */
  IWebSocketHandShakeResponse getWebSocketHandShakeResponse();
}
