/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.performance.actionmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import ch.nolix.base.errorcontrol.logging.Logger;
import ch.nolix.base.validation.performance.ActionMediator;
import ch.nolix.baseapi.errorcontrol.generalexception.GeneralException;
import ch.nolix.system.time.main.Time;
import ch.nolix.systemapi.time.main.TimeZone;

/**
 * @author Silvan Wyss
 */
final class HasLinearOrLowerTimeComplexityTest {
  @Test
  void testCase_hasLinearOrLowerTimeComplexity_whenHasConstantTimeComplexity() {
    // setup
    final var testUnit = ActionMediator.forObjectSupplierAndAction(
      n -> n,
      _ -> {
        if (Time.ofNowAndTimeZone(TimeZone.UTC).getMillisecondOfSecond() > 1_000) {
          Logger.logError("error");
        }
      });

    // execute & verify
    assertThatRunning(testUnit::hasLinearOrLowerTimeComplexity).doesNotThrowException();
  }

  @Test
  void testCase_hasLinearOrLowerTimeComplexity_whenHasLinearTimeComplexity() {
    // setup
    final var testUnit = ActionMediator.forObjectSupplierAndAction(
      n -> n,
      n -> {
        for (var i = 1; i <= n; i++) {
          if (Time.ofNowAndTimeZone(TimeZone.UTC).getMillisecondOfSecond() > 1_000) {
            Logger.logError("error");
          }
        }
      });

    // execute & verify
    assertThatRunning(testUnit::hasLinearOrLowerTimeComplexity).doesNotThrowException();
  }

  @Test
  @Disabled
  void testCase_hasLinearOrLowerTimeComplexity_whenHasQuadraticTimeComplexity() {
    // setup
    final var testUnit = ActionMediator.forObjectSupplierAndAction(
      n -> n,
      n -> {
        final var s = n * n;

        for (var i = 1; i <= s; i++) {
          if (Time.ofNowAndTimeZone(TimeZone.UTC).getMillisecondOfSecond() > 1_000) {
            Logger.logError("error");
          }
        }
      });

    // execute & verify
    assertThatRunning(testUnit::hasLinearOrLowerTimeComplexity)
      .throwsException()
      .ofType(GeneralException.class)
      .withMessage("The action of the current ActionMediator does not have the given or a lower time complexity.");
  }
}
