/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.senderandreceiverserver;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketFrame;

final class SslServerChannelInboundHandler extends SimpleChannelInboundHandler<WebSocketFrame> {
  private final SslServer parentWebSocketServer;

  private SslServerEndPoint parentWebSocketServerEndPoint;

  /**
   * Creates a new {@link SslServerChannelInboundHandler} with the given
   * parentWebSocketServer.
   * 
   * @param parentWebSocketServer
   */
  private SslServerChannelInboundHandler(final SslServer parentWebSocketServer) {
    Validator.assertThat(parentWebSocketServer).thatIsNamed("parent web-socket server").isNotNull();

    this.parentWebSocketServer = parentWebSocketServer;
  }

  /**
   * @param sslServer
   * @return a new {@link SslServerChannelInboundHandler} for the given sslServer
   */
  public static SslServerChannelInboundHandler forSslServer(final SslServer sslServer) {
    return new SslServerChannelInboundHandler(sslServer);
  }

  /**
   * Is triggered when the communication is stopped. For example when the client
   * closes the connections. Closes the parent {@link SslServerEndPoint} of the
   * current {@link SslServerChannelInboundHandler}.
   */
  @Override
  public void channelInactive(final ChannelHandlerContext channelHandlerContext) throws Exception {
    if (parentWebSocketServerEndPoint != null) {
      parentWebSocketServerEndPoint.close();
    }

    super.channelInactive(channelHandlerContext);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void channelRead0(
    final ChannelHandlerContext channelHandlerContext,
    final WebSocketFrame webSocketFrame)
  throws Exception {
    if (parentWebSocketServerEndPoint == null) {
      parentWebSocketServerEndPoint = SslServerEndPoint.withChannelHandlerContext(channelHandlerContext);

      // The end point must receive the current message to know its content before it
      // is added to the server.
      final var rawMessage = ((TextWebSocketFrame) webSocketFrame).text();
      parentWebSocketServerEndPoint.receiveRawMessage(rawMessage);

      parentWebSocketServer.takeBackendEndPoint(parentWebSocketServerEndPoint);
    } else if (webSocketFrame instanceof final TextWebSocketFrame textWebSocketFrame) {
      final var rawMessage = textWebSocketFrame.text();

      parentWebSocketServerEndPoint.receiveRawMessageInBackground(rawMessage);
    } else {
      throw InvalidArgumentException.forArgument(webSocketFrame);
    }
  }
}
