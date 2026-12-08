/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPasswordCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AndPasswordCaptorTest {
  @Test
  void testCase_andPassword_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new AndPasswordCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andPassword("my_password"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andPassword_whenHasSuccessor() {
    // define test parameters
    final var password = "my_password";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndPasswordCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andPassword(password);

    // verify
    assertThat(testUnit.getPassword()).isEqualTo(password);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getPassword_whenDoesNotHavePassword() {
    // setup
    final var testUnit = new AndPasswordCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getPassword).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
