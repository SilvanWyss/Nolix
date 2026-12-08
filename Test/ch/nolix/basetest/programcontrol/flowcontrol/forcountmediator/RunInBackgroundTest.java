/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.programcontrol.flowcontrol.forcountmediator;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.base.programcontrol.flowcontrol.ForCountMediator;

/**
 * @author Silvan Wyss
 */
final class RunInBackgroundTest {
  @Test
  void testCase_runInBackground_whenGivenMaxRunCountIs0() {
    // setup
    final var mockRunnable = Mockito.mock(Runnable.class);
    final var testUnit = ForCountMediator.forMaxRunCount(0);

    // execute
    final var result = testUnit.runInBackground(mockRunnable);
    result.waitUntilIsFinished();

    // verify
    assertThat(result.isFinishedSuccessfully()).isTrue();
    Mockito.verify(mockRunnable, Mockito.never()).run();
  }

  @Test
  void testCase_runInBackground_whenGivenMaxRunCountIs1() {
    // setup
    final var mockRunnable = Mockito.mock(Runnable.class);
    final var testUnit = ForCountMediator.forMaxRunCount(1);

    // execute
    final var result = testUnit.runInBackground(mockRunnable);
    result.waitUntilIsFinished();

    // verify
    assertThat(result.isFinishedSuccessfully()).isTrue();
    Mockito.verify(mockRunnable).run();
  }

  @Test
  void testCase_runInBackground_whenGivenMaxRunCountIs5() {
    // setup
    final var mockRunnable = Mockito.mock(Runnable.class);
    final var testUnit = ForCountMediator.forMaxRunCount(5);

    // execute
    final var result = testUnit.runInBackground(mockRunnable);
    result.waitUntilIsFinished();

    // verify
    assertThat(result.isFinishedSuccessfully()).isTrue();
    Mockito.verify(mockRunnable, Mockito.times(5)).run();
  }
}
