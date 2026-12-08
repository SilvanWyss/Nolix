/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.forargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForLoginNameCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ForLoginNameCaptorTest {
  @Test
  void testCase_forLoginName_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ForLoginNameCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.forLoginName("login_name"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_forLoginName_whenHasSuccessor() {
    // define test parameters
    final var loginName = "login_name";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForLoginNameCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forLoginName(loginName);

    // verify
    assertThat(testUnit.getLoginName()).isEqualTo(loginName);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getLoginName_whenDoesNotHaveLoginName() {
    // setup
    final var testUnit = new ForLoginNameCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getLoginName).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
