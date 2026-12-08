/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.programcontrol.flowcontrol.forcountmediator;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.base.programcontrol.flowcontrol.ForCountMediator;

/**
 * @author Silvan Wyss
 */
final class RunTest {
  @Test
  void testCase_run_whenGivenMaxRunCountIs0() {
    // setup
    final var mockRunnable = Mockito.mock(Runnable.class);
    final var testUnit = ForCountMediator.forMaxRunCount(0);

    // execute
    testUnit.run(mockRunnable);

    // verify
    Mockito.verify(mockRunnable, Mockito.never()).run();
  }

  @Test
  void testCase_run_whenGivenMaxRunCountIs1() {
    // setup
    final var mockRunnable = Mockito.mock(Runnable.class);
    final var testUnit = ForCountMediator.forMaxRunCount(1);

    // execute
    testUnit.run(mockRunnable);

    // verify
    Mockito.verify(mockRunnable).run();
  }

  @Test
  void testCase_run_whenGivenMaxRunCountIs5() {
    // setup
    final var mockRunnable = Mockito.mock(Runnable.class);
    final var testUnit = ForCountMediator.forMaxRunCount(5);

    // execute
    testUnit.run(mockRunnable);

    // verify
    Mockito.verify(mockRunnable, Mockito.times(5)).run();
  }
}
