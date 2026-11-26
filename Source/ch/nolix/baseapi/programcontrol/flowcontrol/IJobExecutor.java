/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.programcontrol.flowcontrol;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
public interface IJobExecutor {
  /**
   * @return true if the current {@link IJobExecutor} has caught an error, false
   *         otherwise
   */
  boolean caughtError();

  /**
   * @return the error of the current {@link IJobExecutor}
   * @throws ArgumentDoesNotHaveAttributeException if the current
   *                                               {@link IJobExecutor} does not
   *                                               have an error
   */
  Throwable getError();

  /**
   * @return the number of finished steps of the current {@link IJobExecutor}
   */
  int getFinishedStepRunCount();

  /**
   * @return true if the current {@link IJobExecutor} has a condition, false
   *         otherwise
   */
  boolean hasCondition();

  /**
   * @return true if the current {@link IJobExecutor} has a max run count, false
   *         otherwise
   */
  boolean hasMaxRunCount();

  /**
   * @return true if the current {@link IJobExecutor} has a time interval, false
   *         otherwise
   */
  boolean hasTimeInterval();

  /**
   * @return true if the current {@link IJobExecutor} is finished, false otherwise
   */
  boolean isFinished();

  /**
   * @return true if the current {@link IJobExecutor} is finished successfully,
   *         false otherwise
   */
  boolean isFinishedSuccessfully();

  /**
   * @return true if the current {@link IJobExecutor} is running, false otherwise
   */
  boolean isRunning();
}
