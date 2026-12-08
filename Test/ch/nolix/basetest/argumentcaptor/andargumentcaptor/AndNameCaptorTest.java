/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AndNameCaptorTest {
  @Test
  void testCase_andName_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new AndNameCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andName("my_name"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andName_whenHasSuccessor() {
    // define test parameters
    final var name = "my_name";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndNameCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andName(name);

    // verify
    assertThat(testUnit.getName()).isEqualTo(name);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getName_whenDoesNotHaveName() {
    // setup
    final var testUnit = new AndNameCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getName).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
