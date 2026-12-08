/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndLoginNameCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AndLoginNameCaptorTest {
  @Test
  void testCase_andLoginName_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new AndLoginNameCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andLoginName("my_login_name"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andLoginName_whenHasSuccessor() {
    // define test parameters
    final var loginName = "my_login_name";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndLoginNameCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andLoginName(loginName);

    // verify
    assertThat(testUnit.getLoginName()).isEqualTo(loginName);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getLoginName_whenDoesNotHaveLoginName() {
    // setup
    final var testUnit = new AndLoginNameCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getLoginName).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
