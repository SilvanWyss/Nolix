/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.errorcontrol.logging;

import ch.nolix.baseapi.errorcontrol.logging.HarmLevel;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractLogHandler {
  public static final HarmLevel DEFAULT_MIN_HARM_LEVEL = HarmLevel.INFO;

  private final HarmLevel minHarmLevel;

  /**
   * Creates a new {@link AbstractLogHandler}.
   */
  protected AbstractLogHandler() {
    this(DEFAULT_MIN_HARM_LEVEL);
  }

  /**
   * Creates a new {@link AbstractLogHandler} with the given minHarmLevel.
   * 
   * @param minHarmLevel
   */
  protected AbstractLogHandler(final HarmLevel minHarmLevel) {
    if (minHarmLevel == null) {
      throw new IllegalArgumentException("The given min harm level is null.");
    }

    this.minHarmLevel = minHarmLevel;
  }

  /**
   * @return the min {@link HarmLevel} of the current {@link AbstractLogHandler}
   */
  public final HarmLevel getMinHarmLevel() {
    return minHarmLevel;
  }

  /**
   * @param logEntry
   * @return true if the current {@link AbstractLogHandler} would log the given
   *         logEntry, false otherwise
   */
  public final boolean wouldLog(final LogEntry logEntry) {
    return logEntry != null && !logEntry.getHarmLevel().isLowerThan(getMinHarmLevel());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected final void finalize() throws Throwable {
    // Does nothing.
  }

  /**
   * Logs the given logEntry.
   * 
   * @param logEntry
   */
  protected abstract void log(final LogEntry logEntry);

  /**
   * Logs the given logEntry if the current {@link AbstractLogHandler} would log
   * it.
   * 
   * @param logEntry
   */
  final void takeLogEntry(final LogEntry logEntry) {
    if (wouldLog(logEntry)) {
      logSafely(logEntry);
    }
  }

  /**
   * Logs the given logEntry. Catches all errors that occur.
   * 
   * @param logEntry
   */
  private void logSafely(final LogEntry logEntry) {
    try {
      log(logEntry);
    } catch (final Throwable _) { // NOSONAR: All Throwable must be caught.
      System.err.println("An error occurred by writing a log entry."); // NOSONAR: This is a logger.
    }
  }
}
