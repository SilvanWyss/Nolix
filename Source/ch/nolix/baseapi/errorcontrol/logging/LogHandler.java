/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.errorcontrol.logging;

/**
 * @author Silvan Wyss
 */
public interface LogHandler {
  /**
   * @return the min {@link HarmLevel} of the current {@link LogHandler}
   */
  HarmLevel getMinHarmLevel();

  /**
   * @param logEntry
   * @return true if the current {@link LogHandler} would log the given logEntry,
   *         false otherwise
   */
  boolean wouldLog(ILogEntry logEntry);
}
