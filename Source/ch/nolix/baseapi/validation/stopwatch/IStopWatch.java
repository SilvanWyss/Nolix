/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.stopwatch;

/**
 * @author Silvan Wyss
 */
public interface IStopWatch {
  /**
   * @return the total running time of the current {@link IStopWatch} in
   *         milliseconds
   */
  long getTotalRunningTimeInMilliseconds();

  /**
   * @return true if the current {@link IStopWatch} is running, false otherwise
   */
  boolean isRunning();

  /**
   * Starts the current {@link IStopWatch}.
   * 
   * @throws RuntimeException if the current {@link IStopWatch} is running already
   */
  void start();

  /**
   * Stops the current {@link IStopWatch}.
   * 
   * @throws RuntimeException if the current {@link IStopWatch} is not running
   */
  void stop();

  /**
   * Stops the current {@link IStopWatch}.
   * 
   * @return the number of milliseconds since the latest start of the current
   *         {@link IStopWatch}
   * @throws RuntimeException if the current {@link IStopWatch} is not running
   */
  long stopAndGetMillisecondsSinceLatestStart();

  /**
   * Stops the current {@link IStopWatch}.
   * 
   * @return the total running time of the current {@link IStopWatch} in
   *         milliseconds
   * @throws RuntimeException if the current {@link IStopWatch} is not running
   */
  long stopAndGetTotalRunningTimeInMilliseconds();
}
