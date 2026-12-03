/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.websocket;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.net.websocket.IWebSocketHandShakeRequest;
import ch.nolix.baseapi.net.websocket.IWebSocketHandShakeResponse;

/**
 * @author Silvan Wyss
 */
public final class WebSocketHandShakeRequest implements IWebSocketHandShakeRequest {
  private static final String SEC_WEBSOCKET_KEY_HEADER = "Sec-WebSocket-Key";

  private final String secWebSocketKey;

  /**
   * Creates a new {@link WebSocketHandShakeRequest} with the given lines.
   * 
   * @param lines
   */
  private WebSocketHandShakeRequest(final ExtendedIterable<String> lines) {
    secWebSocketKey = lines
      .getStoredFirst(l -> l.startsWith(SEC_WEBSOCKET_KEY_HEADER))
      .substring(SEC_WEBSOCKET_KEY_HEADER.length() + 2);
  }

  /**
   * @param lines
   * @return a new {@link WebSocketHandShakeRequest} from the given lines
   */
  public static WebSocketHandShakeRequest fromLines(final ExtendedIterable<String> lines) {
    return new WebSocketHandShakeRequest(lines);
  }

  /**
   * @param lines
   * @return true if the given lines can be a {@link WebSocketHandShakeRequest},
   *         false otherwise
   */
  public static boolean canBe(final ExtendedIterable<String> lines) {
    return lines.containsMatching(l -> l.contains(WebSocketHandShakeRequest.SEC_WEBSOCKET_KEY_HEADER));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getSecWebSocketKey() {
    return secWebSocketKey;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IWebSocketHandShakeResponse getWebSocketHandShakeResponse() {
    return WebSocketHandShakeResponse.withSecWebSocketKey(secWebSocketKey);
  }
}
