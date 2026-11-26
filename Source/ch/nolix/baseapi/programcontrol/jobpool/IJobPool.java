/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.programcontrol.jobpool;

import ch.nolix.baseapi.programcontrol.future.IFuture;

/**
 * @author Silvan Wyss
 */
public interface IJobPool {
  /**
   * @return true if the current {@link IJobPool} contains waiting jobs, false
   *         otherwise
   */
  boolean containsWaitingJobs();

  /**
   * Enqueues the given job to the current {@link IJobPool}.
   * 
   * @param job
   * @return a {@link IFuture} for the given job
   * @throws RuntimeException if the given job is null
   */
  IFuture enqueue(Runnable job);

  /**
   * @return true if the current {@link IJobPool} is idle, false otherwise
   */
  boolean isIdle();
}
