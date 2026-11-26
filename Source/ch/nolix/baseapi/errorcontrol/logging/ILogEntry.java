/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.errorcontrol.logging;

/**
 * @author Silvan Wyss
 */
public interface ILogEntry {
  /**
   * @return the additional info lines of the current {@link ILogEntry}
   */
  Iterable<String> getAdditionalInfoLines();

  /**
   * @return the creation time of the current {@link ILogEntry} in milliseconds
   *         since 1970
   */
  long getCreationTimeInMillisecondsSince1970();

  /**
   * @return the {@link HarmLevel} of the current {@link ILogEntry}
   */
  HarmLevel getHarmLevel();

  /**
   * @return the message of the current {@link ILogEntry}
   */
  String getMessage();
}
