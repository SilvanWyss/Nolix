/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.senderandreceiverserver;

import ch.nolix.base.net.websocket.WebSocketCompleteMessage;
import ch.nolix.base.programcontrol.worker.AbstractBatchWorker;
import ch.nolix.base.validation.validator.Validator;

final class WebEndPointMessageListener extends AbstractBatchWorker {
  private final WebSocketEndPoint parentWebEndPoint;

  /**
   * Creates a new {@link WebEndPointMessageListener} with the given
   * parentWebEndPoint.
   * 
   * @param parentWebEndPoint
   */
  private WebEndPointMessageListener(final WebSocketEndPoint parentWebEndPoint) {
    Validator.assertThat(parentWebEndPoint).thatIsNamed("parent WebEndPoint").isNotNull();

    this.parentWebEndPoint = parentWebEndPoint;

    start();
  }

  /**
   * @param webSocketEndPoint
   * @return a new {@link WebEndPointMessageListener} for the given
   *         webSocketEndPoint
   */
  public static WebEndPointMessageListener forWebEndPoint(final WebSocketEndPoint webSocketEndPoint) {
    return new WebEndPointMessageListener(webSocketEndPoint);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void runStep() {
    final var message = //
    WebSocketCompleteMessage.fromIsOpenFunctionAndInputStreamAndControlFrameTaker(
      parentWebEndPoint::isOpen,
      parentWebEndPoint.getStoredInputStream(),
      parentWebEndPoint::receiveControlFrame);

    receiveMessage(message);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected boolean shouldRunNextStep() {
    return parentWebEndPoint.isOpen();
  }

  /**
   * Lets the parent web end point of the current
   * {@link WebEndPointMessageListener} receive the given message in background if
   * the given message is not empty.
   * 
   * @param message
   */
  private void receiveMessage(final String message) {
    // A web socket can send frames that contain a payload of length 0 resp. an
    // empty message.
    if (!message.isEmpty()) {
      parentWebEndPoint.receiveRawMessageInBackground(message);
    }
  }

  /**
   * Lets the parent web end point of the current
   * {@link WebEndPointMessageListener} receive the given message if the given
   * message is complete.
   * 
   * @param message
   */
  private void receiveMessage(final WebSocketCompleteMessage message) {
    if (message.isComplete()) {
      receiveMessage(message.getMessage());
    }
  }
}
