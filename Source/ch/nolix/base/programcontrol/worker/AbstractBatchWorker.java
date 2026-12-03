/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.programcontrol.worker;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractBatchWorker extends AbstractWorker {
  /**
   * {@inheritDoc}
   */
  @Override
  protected final void run() {
    while (shouldRunNextStep()) {
      runStep();
    }
  }

  /**
   * Runs a step of the current {@link AbstractBatchWorker}.
   */
  protected abstract void runStep();

  /**
   * @return true if the current {@link AbstractBatchWorker} should run a next
   *         step, false otherwise
   */
  protected abstract boolean shouldRunNextStep();
}
