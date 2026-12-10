/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.websocket;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.net.websocket.IWebSocketHandShakeResponse;

/**
 * @author Silvan Wyss
 */
public final class WebSocketHandShakeResponse implements IWebSocketHandShakeResponse {
  public static final String WEB_SOCKET_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

  public static final String SEC_WEBSOCKET_ACCEPT_HEADER = "Sec-WebSocket-Accept";

  public static final String SEC_WEBSOCKET_PROTOCOL_HEADER = "Sec-WebSocket-Protocol";

  private final String secWebSocketKey;

  private final String secWebSocketAccept;

  /**
   * Creates a new {@link WebSocketHandShakeResponse} with the given
   * secWebSocketKey.
   * 
   * @param secWebSocketKey
   */
  private WebSocketHandShakeResponse(final String secWebSocketKey) {
    Validator.assertThat(secWebSocketKey).thatIsNamed("sec web socket key").isNotNull();

    this.secWebSocketKey = secWebSocketKey;

    final var secWebSocketKeyAndWebSocketGuid = secWebSocketKey + WEB_SOCKET_GUID;
    try {
      final var messageDigest = //
      MessageDigest.getInstance("SHA-1"); // NOSONAR: For web sockets the SHA-1 algorithm is required.

      final var bytes = messageDigest.digest(secWebSocketKeyAndWebSocketGuid.getBytes(StandardCharsets.UTF_8));
      secWebSocketAccept = Base64.getEncoder().encodeToString(bytes);
    } catch (final NoSuchAlgorithmException noSuchAlgorithmException) {
      throw WrapperException.forError(noSuchAlgorithmException);
    }
  }

  /**
   * @param secWebSocketKey
   * @return a new {@link WebSocketHandShakeResponse} with the given
   *         secWebSocketKey
   */
  public static WebSocketHandShakeResponse withSecWebSocketKey(final String secWebSocketKey) {
    return new WebSocketHandShakeResponse(secWebSocketKey);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getSecWebSocketAccept() {
    return secWebSocketAccept;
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
  public String toString() {
    return //
    "HTTP/1.1 101 Switching Protocols\r\n"
    + "Upgrade: websocket\r\n"
    + "Connection: Upgrade\r\n"
    + SEC_WEBSOCKET_ACCEPT_HEADER + ": " + secWebSocketAccept + "\r\n"
    + "\r\n";
  }
}
