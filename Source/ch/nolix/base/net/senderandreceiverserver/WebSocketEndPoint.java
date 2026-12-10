/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.senderandreceiverserver;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

import ch.nolix.base.net.websocket.WebSocketFrame;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.net.netproperty.ConnectionType;
import ch.nolix.baseapi.net.netproperty.PeerType;
import ch.nolix.baseapi.net.netproperty.SecurityMode;
import ch.nolix.baseapi.net.senderandreceiverserver.TargetInfoState;
import ch.nolix.baseapi.net.senderandreceiverserverprotocol.MessageType;
import ch.nolix.baseapi.net.websocket.IWebSocketFrame;
import ch.nolix.baseapi.net.websocket.WebSocketFrameOpcodeMeaning;

final class WebSocketEndPoint extends AbstractNetEndPoint {
  private static final int CONNECT_TIMEOUT_IN_MILLISECONDS = 500;

  private final PeerType peerType;

  private final Socket socket;

  private final InputStream socketInputStream;

  private final OutputStream socketOutputStream;

  /**
   * Creates a new {@link WebSocketEndPoint} with the given socket,
   * socketInputStream and socketOutputStream.
   * 
   * @param socket
   * @param socketInputStream
   * @param socketOutputStream
   */
  private WebSocketEndPoint(
    final Socket socket,
    final InputStream socketInputStream,
    final OutputStream socketOutputStream) {
    super(TargetInfoState.WAITING_TO_TARGET_INFO);

    Validator.assertThat(socket).thatIsNamed(Socket.class).isNotNull();
    Validator.assertThat(socketInputStream).thatIsNamed("socket input stream").isNotNull();
    Validator.assertThat(socketOutputStream).thatIsNamed("socket output stream").isNotNull();

    peerType = PeerType.BACKEND;
    this.socket = socket;
    this.socketInputStream = socketInputStream;
    this.socketOutputStream = socketOutputStream;

    createMessageListenerAndWaitToTargetInfo();
  }

  /**
   * @param socket
   * @param socketInputStream
   * @param socketOutputStream
   * @return a new {@link WebSocketEndPoint} with the given socket,
   *         socketInputStream and socketOutputStream
   */
  public static WebSocketEndPoint withSocketAndSocketInputStreamAndSocketOutputStream(
    final Socket socket,
    final InputStream socketInputStream,
    final OutputStream socketOutputStream) {
    return new WebSocketEndPoint(socket, socketInputStream, socketOutputStream);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ConnectionType getConnectionType() {
    return ConnectionType.WEB_SOCKET;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public PeerType getPeerType() {
    return peerType;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public SecurityMode getSecurityMode() {
    return SecurityMode.NONE;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void noteClose() {
    if (canWork()) {
      sendRawMessage(MessageType.CLOSE_MESSAGE.getPrefix());
    }

    try {
      socket.close();
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void sendRawMessage(final String rawMessage) {
    final var webSocketFrame = //
    WebSocketFrame.withFinBitAndOpCodeAndMaskBitAndPayload(
      true,
      WebSocketFrameOpcodeMeaning.TEXT_FRAME,
      false,
      rawMessage);

    sendFrame(webSocketFrame);
  }

  /**
   * @return the input stream of the current {@link WebSocketEndPoint}
   */
  InputStream getStoredInputStream() {
    return socketInputStream;
  }

  /**
   * Lets the current {@link WebSocketEndPoint} receive the given controlFrame.
   * 
   * @param controlFrame
   */
  void receiveControlFrame(final WebSocketFrame controlFrame) {
    switch (controlFrame.getOpcodeMeaning()) {
      case PING:
        sendPongFrameForPingFrame(controlFrame);
        break;
      case CONNECTION_CLOSE:
        close();
        break;
      default:
        throw InvalidArgumentException.forArgumentAndArgumentName(controlFrame, "control frame");
    }
  }

  /**
   * @return true if the socket of the current {@link WebSocketEndPoint} is not
   *         closed, false otherwise
   */
  private boolean canWork() {
    return !socket.isClosed();
  }

  /**
   * Creates a message listener for the current {@link WebSocketEndPoint} and
   * waits until the current {@link WebSocketEndPoint} has a target info.
   */
  private void createMessageListenerAndWaitToTargetInfo() {
    WebEndPointMessageListener.forWebEndPoint(this);

    waitToTargetInfo();
  }

  /**
   * Sends the given bytes.
   * 
   * @param bytes
   * @throws RuntimeException if the current {@link WebSocketEndPoint} is closed
   */
  private void sendBytes(final byte[] bytes) {
    assertIsOpen();

    try {
      socketOutputStream.write(bytes);
      socketOutputStream.flush();
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * Sends the given frame.
   * 
   * @param frame
   */
  private void sendFrame(final IWebSocketFrame frame) {
    sendBytes(frame.toBytes());
  }

  /**
   * Sends a pong frame for the given pingFrame.
   * 
   * @param pingFrame
   */
  private void sendPongFrameForPingFrame(final WebSocketFrame pingFrame) {
    sendFrame(pingFrame.createPongFrame());
  }

  /**
   * Waits until the current {@link WebSocketEndPoint} has a target info.
   * 
   * @throws RuntimeException if the current {@link WebSocketEndPoint} does not
   *                          receive a target info before the timeout
   */
  private void waitToTargetInfo() {
    FlowController.forMaxMilliseconds(CONNECT_TIMEOUT_IN_MILLISECONDS).waitUntil(this::hasTargetInfo);

    if (!hasTargetInfo()) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "reached timeout while waiting to target");
    }
  }
}
