/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.programcontrol.process;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.generalstate.staterequest.FinishRequestable;

/**
 * @author Silvan Wyss
 */
final class FinishRequestableTest {
  @Test
  void testCase_isRunning_whenIsFinished() {
    // setup
    final FinishRequestable testUnit = () -> true;

    // execute
    final var result = testUnit.isRunning();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isRunning_whenIsNotFinished() {
    // setup
    final FinishRequestable testUnit = () -> false;

    // execute
    final var result = testUnit.isRunning();

    // verify
    assertThat(result).isTrue();
  }
}
