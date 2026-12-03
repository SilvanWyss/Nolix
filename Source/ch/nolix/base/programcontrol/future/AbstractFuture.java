/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.programcontrol.future;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.programcontrol.future.IFuture;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractFuture implements IFuture {
  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isFinishedSuccessfully() {
    return isFinished() && !caughtError();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isFinishedWithError() {
    return isFinished() && caughtError();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void waitUntilIsFinishedSuccessfully() {
    waitUntilIsFinished();

    handleProbableError();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void waitUntilIsFinishedSuccessfully(final int timeoutInMilliseconds) {
    waitUntilIsFinished(timeoutInMilliseconds);

    handleProbableError();
  }

  /**
   * @throws RuntimeException that describes the error the current
   *                          {@link AbstractFuture} has caught
   */
  private void handleError() {
    if (getError().getMessage() == null || getError().getMessage().isBlank()) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(
        this,
        "has caught a '" + getError().getClass().getName() + "'");
    }

    throw InvalidArgumentException.forArgumentAndErrorPredicate(
      this,
      "has caught the error '" + getError().getClass().getName() + ": " + getError().getMessage() + "'");
  }

  /**
   * @throws RuntimeException if the current {@link AbstractFuture} has caught an
   *                          error
   */
  private void handleProbableError() {
    if (caughtError()) {
      handleError();
    }
  }
}
