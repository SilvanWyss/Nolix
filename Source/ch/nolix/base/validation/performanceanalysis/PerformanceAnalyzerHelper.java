/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.performanceanalysis;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.LongToDoubleFunction;

import ch.nolix.base.foundation.math.NumberComparator;
import ch.nolix.base.validation.stopwatch.DurationFinder;
import ch.nolix.base.validation.stopwatch.StopWatch;

/**
 * @author Silvan Wyss
 */
public final class PerformanceAnalyzerHelper {
  /**
   * Prevents that an instance of the {@link PerformanceAnalyzerHelper} can be
   * created.
   */
  private PerformanceAnalyzerHelper() {
  }

  /**
   * @param objectSupplier
   * @param action
   * @param timeComplexityFunction
   * @param <O>                    the type of the objects the given
   *                               objectSupplier supplies
   * @return true if the given action runs at least once with the given
   *         timeComplexityFunction or a lower time complexity on the objects from
   *         the given objectSupplier, false otherwise
   */
  public static <O> boolean onObjectsFromObjectSupplierActionRunsAtLeastOnceWithGivenOrLowerTimeComplexity(
    final IntFunction<O> objectSupplier,
    final Consumer<O> action,
    final LongToDoubleFunction timeComplexityFunction) {
    final var stopWatch = StopWatch.createStartedStopWatch();
    var maxRunCount = 5;

    while (stopWatch.getTotalRunningTimeInMilliseconds() < 5_000) {
      final var passed = //
      onObjectsFromObjectSupplierUpToMaxRunCountActionRunsWithGivenOrLowerTimeComplexity(
        objectSupplier,
        maxRunCount,
        action,
        timeComplexityFunction);

      if (passed) {
        final var resultIsFinal = //
        resultIsFinalAccordingToTotalRunningTimeInMillisecondsAndTotalRunCount(
          stopWatch.getTotalRunningTimeInMilliseconds(),
          maxRunCount);

        if (resultIsFinal) {
          return true;
        }
      }

      maxRunCount *= 5;
    }

    return false;

  }

  /**
   * @param objectSupplier
   * @param maxRunCount
   * @param action
   * @param timeComplexityFunction
   * @param <O>                    the type of the objects the given
   *                               objectSupplier supplies
   * @return true if the given action runs on objects from the given
   *         objectSupplier up to the given maxRunCount with the time complexity
   *         of the given timeComplexityFunction or with a lower one, false
   *         otherwise
   */
  private static <O> boolean onObjectsFromObjectSupplierUpToMaxRunCountActionRunsWithGivenOrLowerTimeComplexity(
    final IntFunction<O> objectSupplier,
    final int maxRunCount,
    final Consumer<O> action,
    final LongToDoubleFunction timeComplexityFunction) {
    var latestTimeComplexityInvariant = 0.0;

    for (var runCount = 5; runCount <= maxRunCount; runCount *= 5) {
      final var optionalTimeComplexityInvariant = //
      getOptionalTimeComplexityInvariantOfActionOnObjectFromObjectSupplierByRunCountAndTimeComplexityFunction(
        objectSupplier,
        runCount,
        action,
        timeComplexityFunction);

      if (optionalTimeComplexityInvariant.isPresent()) {
        final var timeComplexityInvariant = optionalTimeComplexityInvariant.get();
        final var goodWillTimeComplexityInvariant = 1.1 * timeComplexityInvariant;

        if (latestTimeComplexityInvariant > 0.0 && goodWillTimeComplexityInvariant < latestTimeComplexityInvariant) {
          return false;
        }

        if (NumberComparator.isZero(latestTimeComplexityInvariant)) {
          latestTimeComplexityInvariant = timeComplexityInvariant;
        } else {
          latestTimeComplexityInvariant = (0.2 * latestTimeComplexityInvariant) + (0.8 * timeComplexityInvariant);
        }
      }
    }

    return true;
  }

  /**
   * @param objectSupplier
   * @param runCount
   * @param action
   * @param timeComplexityFunction
   * @param <O>                    the type of the objects the given
   *                               objectSupplier supplies
   * @return the time complexity invariant of the given action on an object from
   *         the given objectSupplier for the given runCount if the runtime is
   *         measurable, an empty {@link Optional} otherwise
   */
  private static <O> Optional<Double> //
  getOptionalTimeComplexityInvariantOfActionOnObjectFromObjectSupplierByRunCountAndTimeComplexityFunction(
    final IntFunction<O> objectSupplier,
    final int runCount,
    final Consumer<O> action,
    final LongToDoubleFunction timeComplexityFunction) {
    final var runtimeInMilliseconds = //
    getRuntimeInMillisecondsOfActionOnObjectFromObjectSupplierByRunCount(objectSupplier, runCount, action);

    if (runtimeInMilliseconds > 10) {
      final var timeComplexity = timeComplexityFunction.applyAsDouble(runCount);
      final double timeComplexityInvariant = timeComplexity / runtimeInMilliseconds;

      return Optional.of(timeComplexityInvariant);
    }

    return Optional.empty();
  }

  /**
   * @param objectSupplier
   * @param runCount
   * @param action
   * @param <O>            the type of the objects the given objectSupplier
   *                       supplies
   * @return the runtime in milliseconds of the given action on an object the
   *         given objectSupplier supplies for the given runCount
   */
  private static <O> int getRuntimeInMillisecondsOfActionOnObjectFromObjectSupplierByRunCount(
    final IntFunction<O> objectSupplier,
    final int runCount,
    final Consumer<O> action) {
    final var object = objectSupplier.apply(runCount);
    final Runnable actionOnObject = () -> action.accept(object);

    return getRuntimeOfActionInMilliseconds(actionOnObject);
  }

  /**
   * @param actionOnObject
   * @return the runtime of the given actionOnObject in milliseconds
   */
  private static int getRuntimeOfActionInMilliseconds(final Runnable actionOnObject) {
    return (int) DurationFinder.getDurationOfActionInMilliseconds(actionOnObject);
  }

  /**
   * @param totalRunningTimeInMilliseconds
   * @param totalRunCount
   * @return true if the result is final according to the given
   *         totalRunningTimeInMilliseconds and the given totalRunCount, false
   *         otherwise
   */
  private static boolean resultIsFinalAccordingToTotalRunningTimeInMillisecondsAndTotalRunCount(
    final long totalRunningTimeInMilliseconds,
    final int totalRunCount) {
    if (totalRunningTimeInMilliseconds > 5_000) {
      return totalRunCount >= 25 /* 5^2 */;
    }

    return totalRunCount >= 1_953_125 /* 5^9 */;
  }
}
