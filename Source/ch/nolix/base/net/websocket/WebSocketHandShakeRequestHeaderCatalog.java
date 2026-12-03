/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.websocket;

/**
 * @author Silvan Wyss
 */
public final class WebSocketHandShakeRequestHeaderCatalog {
  public static final String SEC_WEBSOCKET_KEY_HEADER = "Sec-WebSocket-Key";

  /**
   * Prevents that an instance of the
   * {@link WebSocketHandShakeRequestHeaderCatalog} can be created.
   */
  private WebSocketHandShakeRequestHeaderCatalog() {
  }
}
