/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.programcontrol.jobpool;

import java.util.Optional;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.programcontrol.future.IFuture;
import ch.nolix.baseapi.programcontrol.jobpool.IJobPool;

/**
 * A {@link JobPool} runs jobs in the background. A {@link JobPool} uses an
 * optimal number of {@link Worker}s to run several jobs efficiently.
 * 
 * @author Silvan Wyss
 */
public final class JobPool implements IJobPool {
  private static final int MAX_WORKER_COUNT = 100;

  private final LinkedList<Worker> workers = LinkedList.createEmpty();

  private final LinkedList<JobWrapper> jobWrappers = LinkedList.createEmpty();

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsWaitingJobs() {
    return jobWrappers.containsMatching(JobWrapper::isFresh);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IFuture enqueue(final Runnable job) {
    final var jobWrapper = JobWrapper.withJob(job);

    jobWrappers.addAtEnd(jobWrapper);
    createNewWorkerIfNeeded();

    return Future.forJobWrapper(jobWrapper);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isIdle() {
    return jobWrappers.containsAny();
  }

  /**
   * Removes the next fresh {@link JobWrapper} from the current {@link JobPool} if
   * there is one.
   * 
   * @return the next fresh {@link JobWrapper} of the current {@link JobPool} if
   *         there is one, an empty {@link Optional} otherwise
   */
  synchronized Optional<JobWrapper> removeAndGetOptionalRefNextFreshJobWrapper() {
    final var nextFreshJobWrapper = jobWrappers.getOptionalStoredFirst(JobWrapper::isFresh);

    if (nextFreshJobWrapper.isEmpty()) {
      return Optional.empty();
    }

    jobWrappers.removeStrictlyFirstOccurrenceOf(nextFreshJobWrapper.get());
    return Optional.of(nextFreshJobWrapper.get());
  }

  /**
   * Removes the given worker from the current {@link JobPool}.
   * 
   * @param worker
   */
  synchronized void removeWorker(final Worker worker) {
    workers.removeStrictlyFirstOccurrenceOf(worker);
  }

  /**
   * Creates a new worker for the current {@link JobPool} if a new worker is
   * needed.
   */
  private synchronized void createNewWorkerIfNeeded() {
    if (newWorkerIsNeeded()) {
      final var worker = Worker.forJobPool(this);

      workers.addAtEnd(worker);
    }
  }

  /**
   * @return the number of workers of the current {@link JobPool}
   */
  private int getWorkerCount() {
    return workers.getCount();
  }

  /**
   * @return true if the current {@link JobPool} needs a new worker, false
   *         otherwise
   */
  private synchronized boolean newWorkerIsNeeded() {
    final var workerCount = getWorkerCount();

    return //
    jobWrappers.containsAny()
    && workerCount < MAX_WORKER_COUNT
    && 10 * workerCount < jobWrappers.getCount();
  }
}
