/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.stopwatch;

import ch.nolix.baseapi.validation.stopwatch.IStopWatch;

/**
 * @author Silvan Wyss
 */
public final class StopWatch implements IStopWatch {
  private long totalRunningTimeInMilliseconds;

  private boolean running;

  private long latestStartInMilliseconds;

  /**
   * Creates a new {@link StopWatch}.
   */
  private StopWatch() {
  }

  /**
   * @return a new {@link StopWatch} that is not running
   */
  public static StopWatch createStandingStopWatch() {
    return new StopWatch();
  }

  /**
   * @return a new {@link StopWatch} that is running
   */
  public static StopWatch createStartedStopWatch() {
    final var stopWatch = new StopWatch();

    stopWatch.start();

    return stopWatch;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public synchronized long getTotalRunningTimeInMilliseconds() {
    if (isRunning()) {
      final var durationInMilliseconds = System.currentTimeMillis() - latestStartInMilliseconds;

      return totalRunningTimeInMilliseconds + durationInMilliseconds;
    }

    return totalRunningTimeInMilliseconds;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public synchronized boolean isRunning() {
    return running;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public synchronized void start() {
    assertIsNotRunning();

    latestStartInMilliseconds = System.currentTimeMillis();
    running = true;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public synchronized void stop() {
    assertIsRunning();

    final var durationInMilliseconds = System.currentTimeMillis() - latestStartInMilliseconds;
    totalRunningTimeInMilliseconds += durationInMilliseconds;
    running = false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public synchronized long stopAndGetMillisecondsSinceLatestStart() {
    assertIsRunning();

    final var durationInMilliseconds = System.currentTimeMillis() - latestStartInMilliseconds;
    totalRunningTimeInMilliseconds += durationInMilliseconds;
    running = false;

    return durationInMilliseconds;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public synchronized long stopAndGetTotalRunningTimeInMilliseconds() {
    assertIsRunning();

    final var durationInMilliseconds = System.currentTimeMillis() - latestStartInMilliseconds;
    totalRunningTimeInMilliseconds += durationInMilliseconds;
    running = false;

    return totalRunningTimeInMilliseconds;
  }

  /**
   * @throws RuntimeException if the current {@link StopWatch} is running
   */
  private void assertIsNotRunning() {
    if (isRunning()) {
      throw new IllegalStateException("The current StopWatch is started.");
    }
  }

  /**
   * @throws RuntimeException if the current {@link StopWatch} is not running
   */
  private void assertIsRunning() {
    if (!isRunning()) {
      throw new IllegalStateException("The current StopWatch is not running.");
    }
  }
}
