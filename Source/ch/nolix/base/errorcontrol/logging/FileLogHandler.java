/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.errorcontrol.logging;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import ch.nolix.base.foundation.nolixenvironment.NolixEnvironmentService;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;

/**
 * @author Silvan Wyss
 */
public final class FileLogHandler extends AbstractLogHandler {
  /**
   * {@inheritDoc}
   */
  @Override
  protected void log(final LogEntry logEntry) {
    try {
      final var nolixLogFilePath = Path.of(NolixEnvironmentService.getNolixLogFilePath());

      Files.writeString(
        nolixLogFilePath,
        logEntry.toString() + System.lineSeparator(),
        StandardOpenOption.APPEND);

      for (final var l : logEntry.getAdditionalInfoLines()) {
        Files.writeString(
          nolixLogFilePath,
          "  " + l + System.lineSeparator(),
          StandardOpenOption.APPEND);
      }
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }
}
