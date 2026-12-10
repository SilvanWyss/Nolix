/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.senderandreceiverserver;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

import ch.nolix.base.commontype.inputstreamtool.InputStreamTool;
import ch.nolix.base.commontype.stringtool.StringTool;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.errorcontrol.logging.Logger;
import ch.nolix.base.net.http.HttpRequest;
import ch.nolix.base.net.websocket.WebSocketHandShakeRequest;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.net.senderandreceiverserver.EndPoint;
import ch.nolix.baseapi.net.senderandreceiverserver.SocketType;
import ch.nolix.baseapi.net.senderandreceiverserverprotocol.MessageType;

/**
 * @author Silvan Wyss
 */
public final class SocketHandler {
  private static final InputStreamTool INPUT_STREAM_TOOL = new InputStreamTool();

  /**
   * Prevents that an instance of the {@link SocketHandler} can be created.
   */
  private SocketHandler() {
  }

  /**
   * Handles the given socket for the given server.
   * 
   * @param socket
   * @param server
   */
  public static void handleSocketForServer(final Socket socket, final Server server) {
    final var backendNetEndPoint = createOptionalBackendNetEndPointForSocketAndServer(socket, server);

    if (backendNetEndPoint.isEmpty()) {
      closeSocket(socket);
    } else {
      server.takeBackendEndPoint(backendNetEndPoint.get());
    }
  }

  /**
   * Closes the given socket.
   * 
   * @param socket
   * @throws RuntimeException if an error occurs
   */
  private static void closeSocket(final Socket socket) {
    try {
      socket.close();
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * @param socket
   * @param socketInputStream
   * @param socketOutputStream
   * @param firstReceivedLine
   * @param socketType
   * @param server
   * @return a new optional backend {@link EndPoint} for the given socket
   *         according to the given socketType
   */
  private static Optional<EndPoint> createOptionalBackendNetEndPointForSocketAndServer(
    final Socket socket,
    final InputStream socketInputStream,
    final OutputStream socketOutputStream,
    final String firstReceivedLine,
    final SocketType socketType,
    final Server server) {
    return //
    switch (socketType) {
      case NET_SOCKET_WITH_DEFAULT_TARGET ->
        Optional.of(createSocketEndPointWithDefaultTarget(socket, socketInputStream, socketOutputStream));
      case NET_SOCKET_WITH_CUSTOM_TARGET ->
        Optional.of(
          createSocketEndPointWithCustomTarget(socket, socketInputStream, socketOutputStream, firstReceivedLine));
      case HTTP_SOCKET_OR_WEB_SOCKET ->
        createOptionalBackendNetEndPointForSocketAndServerWhenIsHttpSocketOrWebSocket(socket, socketInputStream,
          socketOutputStream, firstReceivedLine, server);
    };
  }

  /**
   * @param socket
   * @param server
   * @return a new optional backend {@link EndPoint} for the given socket and
   *         server
   */
  private static Optional<EndPoint> createOptionalBackendNetEndPointForSocketAndServer(
    final Socket socket,
    final Server server) {
    final var socketInputStream = getOptionalInputStreamOfSocket(socket);
    final var socketOutputStream = getOptionalOutputStreamOfSocket(socket);

    if (socketInputStream.isEmpty() || socketOutputStream.isEmpty()) {
      return Optional.empty();
    }

    final var firstReceivedLine = INPUT_STREAM_TOOL.readLineFromInputStreamOrNull(socketInputStream.get());

    Logger.logInfo(
      "The current SocketHandler received the first line from the given socket: "
      + StringTool.getInSingleQuotes(firstReceivedLine));

    final var socketType = getSocketTypeFromFirstReceivedLine(firstReceivedLine);

    if (socketType.isEmpty()) {
      return Optional.empty();
    }

    return //
    createOptionalBackendNetEndPointForSocketAndServer(
      socket,
      socketInputStream.get(),
      socketOutputStream.get(),
      firstReceivedLine,
      socketType.get(),
      server);
  }

  /**
   * @param socket
   * @param socketInputStream
   * @param socketOutputStream
   * @param firstReceivedLine
   * @param server
   * @return a new optional backend {@link EndPoint} for the given socket for the
   *         case that the given socket is an HTTP socket or a web socket
   */
  private static Optional<EndPoint> createOptionalBackendNetEndPointForSocketAndServerWhenIsHttpSocketOrWebSocket(
    final Socket socket,
    final InputStream socketInputStream,
    final OutputStream socketOutputStream,
    final String firstReceivedLine,
    final Server server) {
    final var lines = LinkedList.withElement(firstReceivedLine);
    fillUpLinesIntoListUntilReceivesEmptyLine(lines, socketInputStream);

    if (WebSocketHandShakeRequest.canBe(lines)) {
      Logger.logInfo(
        "The current SocketHandler has received the web socket opening handshake request: "
        + StringTool.getInSingleQuotes(lines.toString()));

      final var openingHandshakeResponse = //
      WebSocketHandShakeRequest
        .fromLines(lines)
        .getWebSocketHandShakeResponse()
        .toString();

      Logger.logInfo(
        "The current SocketHandler sends the opening handshake response: "
        + StringTool.getInSingleQuotes(openingHandshakeResponse));

      sendRawMessageToOutputStream(socketOutputStream, openingHandshakeResponse);

      final var webSocketEndPoint = //
      WebSocketEndPoint.withSocketAndSocketInputStreamAndSocketOutputStream(
        socket,
        socketInputStream,
        socketOutputStream);

      return Optional.of(webSocketEndPoint);
    }

    if (HttpRequest.canBe(lines)) {
      sendRawMessageToOutputStream(socketOutputStream, server.getInitialHttpMessage());
    }

    return Optional.empty();
  }

  /**
   * @param socket
   * @param socketInputStream
   * @param socketOutputStream
   * @param firstReceivedLine
   * @return a new {@link SocketEndPoint} with the custom target of the given
   *         firstReceivedLine
   */
  private static SocketEndPoint createSocketEndPointWithCustomTarget(
    final Socket socket,
    final InputStream socketInputStream,
    final OutputStream socketOutputStream,
    final String firstReceivedLine) {
    return //
    SocketEndPoint.withSocketAndSocketInputStreamAndSocketOutputStreamAndSlot(
      socket,
      socketInputStream,
      socketOutputStream,
      ImmutableNode.fromString(firstReceivedLine.substring(1)).getHeader());
  }

  /**
   * @param socket
   * @param socketInputStream
   * @param socketOutputStream
   * @return a new {@link SocketEndPoint} with the default target
   */
  private static SocketEndPoint createSocketEndPointWithDefaultTarget(
    final Socket socket,
    final InputStream socketInputStream,
    final OutputStream socketOutputStream) {
    return //
    SocketEndPoint.withSocketAndSocketInputStreamAndSocketOutputStream(socket, socketInputStream, socketOutputStream);
  }

  /**
   * Reads lines from the given inputStream and adds them to the given lines until
   * an empty line is received.
   * 
   * @param lines
   * @param inputStream
   * @throws RuntimeException if the given inputStream ends before an empty line
   *                          is received
   */
  private static void fillUpLinesIntoListUntilReceivesEmptyLine(
    final LinkedList<String> lines,
    final InputStream inputStream) {
    while (true) {
      final var line = INPUT_STREAM_TOOL.readLineFromInputStreamOrNull(inputStream);

      if (line == null) {
        throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.LINE);
      }

      if (line.isEmpty()) {
        break;
      }

      lines.addAtEnd(line);
    }
  }

  /**
   * @param socket
   * @return the input stream of the given socket if it can be retrieved, an empty
   *         {@link Optional} otherwise
   */
  private static Optional<InputStream> getOptionalInputStreamOfSocket(final Socket socket) {
    try {
      return Optional.of(socket.getInputStream());
    } catch (final IOException ioException) {
      Logger.logError(ioException);

      return Optional.empty();
    }
  }

  /**
   * @param socket
   * @return the output stream of the given socket if it can be retrieved, an
   *         empty {@link Optional} otherwise
   */
  private static Optional<OutputStream> getOptionalOutputStreamOfSocket(final Socket socket) {
    try {
      return Optional.of(socket.getOutputStream());
    } catch (final IOException ioException) {
      Logger.logError(ioException);

      return Optional.empty();
    }
  }

  /**
   * @param firstReceivedLine
   * @return the {@link SocketType} the given firstReceivedLine indicates if there
   *         is one, an empty {@link Optional} otherwise
   */
  private static Optional<SocketType> getSocketTypeFromFirstReceivedLine(
    final String firstReceivedLine) {
    if (firstReceivedLine.equals(MessageType.DEFAULT_TARGET_MESSAGE.getPrefix())) {
      return Optional.of(SocketType.NET_SOCKET_WITH_DEFAULT_TARGET);
    }

    if (firstReceivedLine.startsWith(MessageType.TARGET_MESSAGE.getPrefix())) {
      return Optional.of(SocketType.NET_SOCKET_WITH_CUSTOM_TARGET);
    }

    if (firstReceivedLine.startsWith("G")) {
      return Optional.of(SocketType.HTTP_SOCKET_OR_WEB_SOCKET);
    }

    return Optional.empty();
  }

  /**
   * Sends the given rawMessage to the given outputStream.
   * 
   * @param outputStream
   * @param rawMessage
   * @throws RuntimeException if an error occurs
   */
  private static void sendRawMessageToOutputStream(final OutputStream outputStream, final String rawMessage) {
    try {
      outputStream.write(rawMessage.getBytes(StandardCharsets.UTF_8));
      outputStream.flush();
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }
}
