/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.websocket;

/**
 * @author Silvan Wyss
 */
public interface IWebSocketHandShakeResponse {
  /**
   * @return the Sec-WebSocket-Accept of the current
   *         {@link IWebSocketHandShakeResponse}
   */
  String getSecWebSocketAccept();

  /**
   * @return the Sec-WebSocket-Key of the current
   *         {@link IWebSocketHandShakeResponse}
   */
  String getSecWebSocketKey();
}
