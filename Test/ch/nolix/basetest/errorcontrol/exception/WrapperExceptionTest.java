/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.errorcontrol.exception;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;

/**
 * @author Silvan Wyss
 */
final class WrapperExceptionTest {
  @Test
  void testCase_forError() {
    // setup
    final var exception = new Exception();

    // execute
    final var result = WrapperException.forError(exception);

    // verify
    assertThat(result.getCause()).is(exception);
  }

  @Test
  void testCase_forErrorMessageAndError() {
    // setup
    final var errorMessage = "An Exception arrised.";
    final var exception = new Exception();

    // execute
    final var result = WrapperException.forErrorMessageAndError(errorMessage, exception);

    // verify
    assertThat(result.getMessage()).is(errorMessage);
    assertThat(result.getCause()).is(exception);
  }
}
