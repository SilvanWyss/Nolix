/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webapplication.base;

import java.util.Base64;
import java.util.Optional;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.document.chainednode.ChainedNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.systemapi.webapplication.basewebclientprotocol.CommandProtocol;

final class FileReader {
  private static final int MAX_WAITING_TIME_FOR_FILE_FROM_COUNTERPART_IN_SECONDS = 60;

  private final AbstractWebClient<?, ?> parentBackendWebClient;

  private boolean isWaitingForFileFromCounterpart;

  private byte[] latestOptionalFileFromCounterpart;

  /**
   * Creates a new {@link FileReader} with the given parentBackendWebClient.
   * 
   * @param parentBackendWebClient
   */
  private FileReader(final AbstractWebClient<?, ?> parentBackendWebClient) {
    Validator.assertThat(parentBackendWebClient).thatIsNamed("parent backend web client").isNotNull();

    this.parentBackendWebClient = parentBackendWebClient;
  }

  /**
   * @param backendWebClient
   * @return a new {@link FileReader} for the given backendWebClient
   */
  public static FileReader forBackendWebClient(
    final AbstractWebClient<?, ?> backendWebClient) {
    return new FileReader(backendWebClient);
  }

  /**
   * Lets the counterpart of the client of the current {@link FileReader} select a
   * file.
   * 
   * @return a {@link Optional} with the bytes of the file the counterpart has
   *         selected if the counterpart has selected a file, an empty
   *         {@link Optional} otherwise
   */
  public Optional<byte[]> readOptionalFileFromCounterpart() {
    assertIsNotWaitingForFileFromCounterpart();

    return readOptionalFileFromCounterpartWhenIsNotWaitingForFileFromCounterpart();
  }

  /**
   * Lets the current {@link FileReader} receive the optional file of the given
   * receiveOptionalFileCommand from the counterpart.
   * 
   * @param receiveOptionalFileCommand
   */
  public void receiveOptionalFileFromCounterpart(final ChainedNode receiveOptionalFileCommand) {
    switch (receiveOptionalFileCommand.getChildNodeCount()) {
      case 0:
        receiveEmptyFileSelectionFromCounterpart();
        break;
      case 1:

        final var fileString = receiveOptionalFileCommand.getSingleChildNode().getHeader();

        // The received fileString is a Base64-encoded String.
        final var file = Base64.getDecoder().decode(fileString.substring(fileString.indexOf(',') + 1));

        receiveFileFromCounterpart(file);
        break;
      default:
        throw //
        InvalidArgumentException.forArgumentAndArgumentName(
          receiveOptionalFileCommand,
          "receive optional file commoand");
    }
  }

  /**
   * @throws RuntimeException if the current {@link FileReader} is waiting for a
   *                          file from the counterpart
   */
  private void assertIsNotWaitingForFileFromCounterpart() {
    if (isWaitingForFileFromCounterpart()) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(
        this,
        "is already waiting for a file from the counterpart");
    }
  }

  /**
   * @throws RuntimeException if the current {@link FileReader} is not waiting
   *                          for a file from the counterpart
   */
  private void assertIsWaitingForFileFromCounterpart() {
    if (!isWaitingForFileFromCounterpart()) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "is not waiting for a file from counterpart");
    }
  }

  /**
   * @return true if the current {@link FileReader} is waiting for a file from
   *         the counterpart, false otherwise
   */
  private boolean isWaitingForFileFromCounterpart() {
    return isWaitingForFileFromCounterpart;
  }

  /**
   * @return the file the user selects on the counterpart if the user selects
   *         one, an empty {@link Optional} otherwise, for the case that the
   *         current {@link FileReader} is not waiting for a file from the
   *         counterpart
   */
  private Optional<byte[]> readOptionalFileFromCounterpartWhenIsNotWaitingForFileFromCounterpart() {
    try {
      isWaitingForFileFromCounterpart = true;

      parentBackendWebClient
        .runOnCounterpart(ImmutableChainedNode.withHeader(CommandProtocol.SEND_OPTIONAL_FILE));

      FlowController
        .forMaxSeconds(MAX_WAITING_TIME_FOR_FILE_FROM_COUNTERPART_IN_SECONDS)
        .waitAsLongAs(this::isWaitingForFileFromCounterpart);

      return Optional.ofNullable(latestOptionalFileFromCounterpart);
    } finally {
      isWaitingForFileFromCounterpart = false;
    }
  }

  /**
   * Receives an empty file selection from the counterpart.
   * 
   * @throws RuntimeException if the current {@link FileReader} is not waiting
   *                          for a file from the counterpart
   */
  private void receiveEmptyFileSelectionFromCounterpart() {
    assertIsWaitingForFileFromCounterpart();

    isWaitingForFileFromCounterpart = false;
    latestOptionalFileFromCounterpart = null;
  }

  /**
   * Receives the given file from the counterpart.
   * 
   * @param file
   * @throws RuntimeException if the given file is null
   * @throws RuntimeException if the current {@link FileReader} is not waiting
   *                          for a file from the counterpart
   */
  private void receiveFileFromCounterpart(final byte[] file) {
    Validator.assertThat(file).thatIsNamed(LowerCaseVariableNameCatalog.FILE).isNotNull();
    assertIsWaitingForFileFromCounterpart();

    isWaitingForFileFromCounterpart = false;
    latestOptionalFileFromCounterpart = file; // NOSONAR: The given file can be stored instead of a copy.
  }
}
