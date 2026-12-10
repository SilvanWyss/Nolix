/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.senderandreplierserver;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.generalexception.GeneralException;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.net.netproperty.ConnectionType;
import ch.nolix.baseapi.net.netproperty.PeerType;
import ch.nolix.baseapi.net.netproperty.SecurityMode;
import ch.nolix.baseapi.net.senderandreceiverserver.EndPoint;
import ch.nolix.baseapi.net.senderandreplierserverprotocol.MessageRole;

/**
 * A {@link NetEndPoint} is a {@link AbstractEndPoint} that can send messages to
 * an other {@link NetEndPoint}.
 * 
 * @author Silvan Wyss
 */
public final class NetEndPoint extends AbstractEndPoint {
  private static final int WAITING_FOR_REPLY_TIMEOUT_IN_MILLISECONDS = 1000;

  private final AtomicInteger nextSentPackageIndex = new AtomicInteger(1);

  private final EndPoint memberInternalEndPoint;

  private final ConcurrentHashMap<Integer, CompletableFuture<Package>> pendingReplies = new ConcurrentHashMap<>();

  private volatile boolean closeWasNoted;

  /**
   * Creates a new {@link NetEndPoint} that will connect to the default slot on
   * the given port on the local machine.
   * 
   * @param port
   * @throws RuntimeException if the given port is not in [0, 65535]
   */
  private NetEndPoint(final int port) {
    this(ch.nolix.base.net.senderandreceiverserver.SocketEndPoint.toLocalHostAndPortAndDefaultSlot(port));
  }

  /**
   * Creates a new {@link NetEndPoint} that will connect to the given slot on the
   * given port on the local machine.
   * 
   * @param slot
   * @param port
   * @throws RuntimeException if the given port is not in [0, 65535]
   * @throws RuntimeException if the given slot is null or blank
   */
  private NetEndPoint(final int port, final String slot) {
    this(ch.nolix.base.net.senderandreceiverserver.SocketEndPoint.toLocalHostAndPortAndSlot(port, slot));
  }

  /**
   * Creates a new {@link NetEndPoint} that will connect to the default slot on
   * the HTTP port on the given host.
   * 
   * @param host
   */
  private NetEndPoint(final String host) {
    this(ch.nolix.base.net.senderandreceiverserver.SocketEndPoint.toHostAndHttpPortAndDefaultSlot(host));
  }

  /**
   * Creates a new {@link NetEndPoint} that will connect to the default slot on
   * the given port on the given host.
   * 
   * @param host
   * @param port
   * @throws RuntimeException if the given port is not in [0, 65535]
   */
  private NetEndPoint(final String host, final int port) {
    this(ch.nolix.base.net.senderandreceiverserver.SocketEndPoint.toHostAndPortAndDefaultSlot(host, port));
  }

  /**
   * Creates a new {@link NetEndPoint} that will connect to the given slot on the
   * given port on the given host.
   * 
   * @param host
   * @param port
   * @param slot
   * @throws RuntimeException if the given port is not in [0, 65535]
   * @throws RuntimeException if the given slot is null
   * @throws RuntimeException if the given slot is blank
   */
  private NetEndPoint(final String host, final int port, final String slot) {
    this(ch.nolix.base.net.senderandreceiverserver.SocketEndPoint.toHostAndPortAndSlot(host, port, slot));
  }

  /**
   * Creates a new {@link NetEndPoint} with the given internalEndPoint.
   * 
   * @param internalEndPoint
   * @throws RuntimeException if the given internalEndPoint is null
   */
  private NetEndPoint(final EndPoint internalEndPoint) {
    Validator.assertThat(internalEndPoint).thatIsNamed("internal EndPoint").isNotNull();

    this.memberInternalEndPoint = internalEndPoint;
    createCloseDependencyTo(internalEndPoint);
    internalEndPoint.setReceiver(this::receive);
  }

  /**
   * @param host
   * @param port
   * @return a new {@link NetEndPoint} that will connect to the default slot on
   *         the given port on the given host
   * @throws RuntimeException if the given port is not in [0, 65535]
   */
  public static NetEndPoint toGivenHostAndGivenPortAndDefaultSlot(final String host, final int port) {
    return new NetEndPoint(host, port);
  }

  /**
   * @param host
   * @param port
   * @param slot
   * @return a new {@link NetEndPoint} that will connect to the given slot on the
   *         given port on the given host
   * @throws RuntimeException if the given port is not in [0, 65535]
   * @throws RuntimeException if the given slot is null
   * @throws RuntimeException if the given slot is blank
   */
  public static NetEndPoint toGivenHostAndGivenPortAndGivenSlot(final String host, final int port, final String slot) {
    return new NetEndPoint(host, port, slot);
  }

  /**
   * @param host
   * @return a new {@link NetEndPoint} that will connect to the default slot on
   *         the HTTP port on the given host
   */
  public static NetEndPoint toGivenHostAndHttpPortAndDefaultSlot(final String host) {
    return new NetEndPoint(host);
  }

  /**
   * @param port
   * @return a new {@link NetEndPoint} that will connect to the default slot on
   *         the given port on the local machine
   * @throws RuntimeException if the given port is not in [0, 65535]
   */
  public static NetEndPoint toLocalMachineAndGivenPortAndDefaultSlot(final int port) {
    return new NetEndPoint(port);
  }

  /**
   * @param port
   * @param slot
   * @return a new {@link NetEndPoint} that will connect to the given slot on the
   *         given port on the local machine
   * @throws RuntimeException if the given port is not in [0, 65535]
   * @throws RuntimeException if the given slot is null or blank
   */
  public static NetEndPoint toLocalMachineAndGivenPortAndGivenSlot(final int port, final String slot) {
    return new NetEndPoint(port, slot);
  }

  /**
   * @param internalEndPoint
   * @return a new {@link NetEndPoint} with the given internalEndPoint
   * @throws RuntimeException if the given internalEndPoint is null
   */
  static NetEndPoint withInternalEndPoint(final EndPoint internalEndPoint) {
    return new NetEndPoint(internalEndPoint);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ConnectionType getConnectionType() {
    return memberInternalEndPoint.getConnectionType();
  }

  /**
   * @return the target of the current {@link NetEndPoint}
   * @throws ArgumentDoesNotHaveAttributeException if this net end point does not
   *                                               have a target
   */
  @Override
  public String getCustomTargetSlot() {
    return memberInternalEndPoint.getCustomTargetSlot();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public PeerType getPeerType() {
    return memberInternalEndPoint.getPeerType();
  }

  /**
   * Sends the given message and returns the reply.
   * 
   * @param message
   * @return the reply to the given message if the current {@link NetEndPoint}
   *         stays connected, null otherwise
   * @throws RuntimeException if the current {@link NetEndPoint} does not receive
   *                          a reply within the timeout
   */
  @Override
  public String getReplyForMessage(final String message) {
    return sendAndWaitToReply(message);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public SecurityMode getSecurityMode() {
    return memberInternalEndPoint.getSecurityMode();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasCustomTargetSlot() {
    return memberInternalEndPoint.hasCustomTargetSlot();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void noteClose() {
    closeWasNoted = true;

    // Wakes up all threads that wait to a reply.
    pendingReplies.values().forEach(pr -> pr.complete(null));
  }

  /**
   * @return the internal end point of the current {@link NetEndPoint}
   */
  EndPoint getStoredInternalEndPoint() {
    return memberInternalEndPoint;
  }

  /**
   * Lets the current {@link NetEndPoint} receive the given message.
   * 
   * @param message
   */
  void receive(final String message) {
    receive(Package.createPackageFromString(message));
  }

  /**
   * @return the index of the next sent package. of the current
   *         {@link NetEndPoint}
   */
  int getNextSentPackageIndex() {
    // Returns and increments the next sent package index. Resets the next sent
    // package index before it reaches the maximum value.
    return //
    nextSentPackageIndex.getAndUpdate(
      (final int index) -> {
        if (index == Integer.MAX_VALUE - 1) {
          return 0;
        }

        return index + 1;
      });
  }

  /**
   * Lets the current {@link NetEndPoint} receive the given package.
   * 
   * @param paramPackage
   */
  void receive(final Package paramPackage) {
    // Enumerates the message role of the given package.
    switch (paramPackage.getMessageRole()) { // NOSONAR: A switch-statement allows to add probable additional cases.
      case RESPONSE_EXPECTING_MESSAGE:
        receiveResponseExpectingMessage(paramPackage);
        break;
      default:
        receiveResponse(paramPackage);
    }
  }

  /**
   * Lets the current {@link NetEndPoint} receive a response which is in the
   * given package. A response no thread waits to is ignored.
   *
   * @param paramPackage
   */
  private void receiveResponse(final Package paramPackage) {
    final var pendingReply = pendingReplies.remove(paramPackage.getIndex());

    if (pendingReply != null) {
      pendingReply.complete(paramPackage);
    }
  }

  /**
   * Lets the current {@link NetEndPoint} receive a response expecting message
   * which is in the given package.
   * 
   * @param paramPackage
   */
  private void receiveResponseExpectingMessage(final Package paramPackage) {
    try {
      final String reply = getStoredReplier().apply(paramPackage.getStoredContent());
      if (isOpen()) {
        final var successResponsePackage = //
        Package.withIndexAndMessageRoleAndMessage(paramPackage.getIndex(), MessageRole.SUCCESS_RESPONSE, reply);

        send(successResponsePackage);
      }
    } catch (final Throwable error) { // NOSONAR: All errors must be caught.
      String responseMessage = error.getMessage();
      final var errorResponsePackage = //
      Package.withIndexAndMessageRoleAndMessage(paramPackage.getIndex(), MessageRole.ERROR_RESPONSE, responseMessage);

      send(errorResponsePackage);
    }
  }

  /**
   * Lets the current {@link NetEndPoint} send the given package.
   * 
   * @param paramPackage
   */
  private void send(final Package paramPackage) {
    memberInternalEndPoint.sendMessage(paramPackage.toString());
  }

  /**
   * Sends the given message and waits to the reply.
   * 
   * @param message
   * @return the reply to the given message if the current {@link NetEndPoint}
   *         stays connected, null otherwise
   * @throws RuntimeException if the current {@link NetEndPoint} does not receive
   *                          a reply within the timeout
   */
  private String sendAndWaitToReply(final String message) {
    final var index = getNextSentPackageIndex();
    final var pendingReply = new CompletableFuture<Package>();

    // Registers the pending reply before sending, so that a fast reply cannot get
    // lost.
    pendingReplies.put(index, pendingReply);

    try {
      // Handles the case that the current NetEndPoint is closed.
      if (closeWasNoted || isClosed()) {
        return null;
      }

      final var messagePackage = //
      Package.withIndexAndMessageRoleAndMessage(index, MessageRole.RESPONSE_EXPECTING_MESSAGE, message);

      send(messagePackage);

      final var response = waitToReply(pendingReply);

      if (response == null) {
        return null;
      }

      return //
      switch (response.getMessageRole()) {
        case SUCCESS_RESPONSE ->
          response.getStoredContent();
        case ERROR_RESPONSE ->
          throw GeneralException.withErrorMessage(response.getStoredContent());
        default ->
          throw InvalidArgumentException.forArgumentAndArgumentName(response, LowerCaseVariableNameCatalog.REPLY);
      };
    } finally {
      pendingReplies.remove(index);
    }
  }

  /**
   * Lets the current {@link NetEndPoint} wait until the given pending reply is
   * received or the current {@link NetEndPoint} is closed.
   *
   * @param pendingReply
   * @return the received reply if the current {@link NetEndPoint} stays
   *         connected, null otherwise
   * @throws RuntimeException if the current {@link NetEndPoint} does not receive
   *                          the reply within the timeout
   */
  private Package waitToReply(final CompletableFuture<Package> pendingReply) {
    try {
      return pendingReply.get(WAITING_FOR_REPLY_TIMEOUT_IN_MILLISECONDS, TimeUnit.MILLISECONDS);
    } catch (final TimeoutException _) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "reached timeout before receiving a reply");
    } catch (final InterruptedException interruptedException) {
      Thread.currentThread().interrupt();
      throw WrapperException.forError(interruptedException);
    } catch (final ExecutionException executionException) {
      throw WrapperException.forError(executionException);
    }
  }
}
