/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.websocket;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalstate.staterequest.CompletenessRequestable;

/**
 * @author Silvan Wyss
 */
public final class WebSocketCompleteMessage implements CompletenessRequestable {
  private boolean complete;

  private final LinkedList<Byte> message = LinkedList.createEmpty();

  /**
   * Creates a new {@link WebSocketCompleteMessage} with the given isOpenFunction,
   * inputStream and controlFrameTaker.
   * 
   * @param isOpenFunction
   * @param inputStream
   * @param controlFrameTaker
   */
  private WebSocketCompleteMessage(
    final BooleanSupplier isOpenFunction,
    final InputStream inputStream,
    final Consumer<WebSocketFrame> controlFrameTaker) {
    while (isOpenFunction.getAsBoolean() && isIncomplete()) {
      final var frame = WebSocketFrame.fromInputStream(inputStream);

      addFrame(frame, controlFrameTaker);
    }
  }

  /**
   * Reads a new {@link WebSocketCompleteMessage} from the given inputStream while
   * the given isOpenFunction returns true. Passes the control frames to the given
   * controlFrameTaker.
   * 
   * @param isOpenFunction
   * @param inputStream
   * @param controlFrameTaker
   * @return a new {@link WebSocketCompleteMessage}
   */
  public static WebSocketCompleteMessage fromIsOpenFunctionAndInputStreamAndControlFrameTaker(
    final BooleanSupplier isOpenFunction,
    final InputStream inputStream,
    final Consumer<WebSocketFrame> controlFrameTaker) {
    return new WebSocketCompleteMessage(isOpenFunction, inputStream, controlFrameTaker);
  }

  /**
   * @return the message of the current {@link WebSocketCompleteMessage}
   */
  public String getMessage() {
    return new String(getMessageAsByteArray(), StandardCharsets.UTF_8);
  }

  /**
   * @return the message of the current {@link WebSocketCompleteMessage} as byte
   *         array
   */
  public byte[] getMessageAsByteArray() {
    final var byteArray = new byte[message.getCount()];
    var i = 0;
    for (final var b : message) {
      byteArray[i] = b.byteValue();
      i++;
    }

    return byteArray;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isComplete() {
    return complete;
  }

  /**
   * Adds the payload of the given dataFrame to the current
   * {@link WebSocketCompleteMessage}.
   * 
   * @param dataFrame
   */
  private void addDataFrame(final WebSocketFrame dataFrame) {
    for (final var b : dataFrame.getPayload()) {
      message.addAtEnd(b);
    }

    if (dataFrame.isFinalFragment()) {
      complete = true;
    }
  }

  /**
   * Adds the given frame to the current {@link WebSocketCompleteMessage}. Lets
   * the given controlFrameTaker take the given frame if the given frame is a
   * control frame.
   * 
   * @param frame
   * @param controlFrameTaker
   */
  private void addFrame(final WebSocketFrame frame, final Consumer<WebSocketFrame> controlFrameTaker) {
    final var frameType = frame.getFrameType();

    switch (frameType) {
      case CONTROL_FRAME:
        controlFrameTaker.accept(frame);
        break;
      case DATA_FRAME:
        addDataFrame(frame);
        break;
      default:
        throw InvalidArgumentException.forArgument(frameType);
    }
  }
}
