/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.forargumentcaptor.forpasswordcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPasswordCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForPasswordCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ForPasswordTest {
  @Test
  void testCase_forPassword_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ForPasswordCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.forPassword("password"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_forPassword_whenHasSuccessor() {
    // define test parameters
    final var password = "password";

    // setup
    final var andPasswordCaptor = new AndPasswordCaptor<>();
    final var testUnit = new ForPasswordCaptor<>(andPasswordCaptor);

    // execute
    final var result = testUnit.forPassword(password);

    // verify
    assertThat(testUnit.getPassword()).isEqualTo(password);
    assertThat(result).is(andPasswordCaptor);
  }
}
