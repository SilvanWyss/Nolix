/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.withargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.withargumentcaptor.WithPasswordCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class WithPasswordCaptorTest {
  @Test
  void testCase_getPassword_whenDoesNotHavePassword() {
    // setup
    final var testUnit = new WithPasswordCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getPassword).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withPassword_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new WithPasswordCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.withPassword("secret"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withPassword_whenHasSuccessor() {
    // define test parameters
    final var password = "secret";

    // setup
    final var successor = new WithPasswordCaptor<>();
    final var testUnit = new WithPasswordCaptor<>(successor);

    // execute
    final var result = testUnit.withPassword(password);

    // verify
    assertThat(testUnit.getPassword()).isEqualTo(password);
    assertThat(result).is(successor);
  }
}
