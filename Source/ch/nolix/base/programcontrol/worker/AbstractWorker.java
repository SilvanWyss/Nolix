/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.programcontrol.worker;

import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractWorker {
  private boolean started;

  /**
   * Runs the current {@link AbstractWorker}.
   */
  protected abstract void run();

  /**
   * Starts the current {@link AbstractWorker} in background.
   * 
   * @throws RuntimeException if the current {@link AbstractWorker} is already
   *                          started
   */
  protected final void start() {
    setStarted();

    FlowController.runInBackground(this::run);
  }

  /**
   * @throws RuntimeException if the current {@link AbstractWorker} is already
   *                          started
   */
  private void assertIsNotStarted() {
    if (isStarted()) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "is already started");
    }
  }

  /**
   * @return true if the current {@link AbstractWorker} is started, false
   *         otherwise
   */
  private boolean isStarted() {
    return started;
  }

  /**
   * Sets the current {@link AbstractWorker} as started.
   * 
   * @throws RuntimeException if the current {@link AbstractWorker} is already
   *                          started
   */
  private void setStarted() {
    assertIsNotStarted();

    started = true;
  }
}
