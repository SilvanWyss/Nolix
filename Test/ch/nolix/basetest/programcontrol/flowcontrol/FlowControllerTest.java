/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.programcontrol.flowcontrol;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.foundation.util.FunctionService;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.baseapi.errorcontrol.generalexception.GeneralException;

/**
 * @author Silvan Wyss
 */
final class FlowControllerTest {
  @Test
  void testCase_runInBackground_whenFailingProcessIsGiven() {
    // execute
    final var result = FlowController.runInBackground(() -> {
      throw GeneralException.withErrorMessage("test error");
    });
    result.waitUntilIsFinished();

    // verify
    assertThat(result.isFinishedWithError()).isTrue();
    assertThat(result.getError()).isOfType(GeneralException.class);
  }

  @Test
  void testCase_runInBackground_whenFunctionIsGiven() {
    // execute
    final var result = FlowController.runInBackground(() -> 3 + 4);
    result.waitUntilIsFinished();

    // verify
    assertThat(result.isFinishedSuccessfully()).isTrue();
    assertThat(result.getResult()).isEqualTo(7);
  }

  @Test
  void testCase_runInBackground_whenPassingProcessIsGiven() {
    // execute
    final var result = FlowController.runInBackground(FunctionService::doNothing);
    result.waitUntilIsFinished();

    // verify
    assertThat(result.isFinishedSuccessfully()).isTrue();
  }
}
