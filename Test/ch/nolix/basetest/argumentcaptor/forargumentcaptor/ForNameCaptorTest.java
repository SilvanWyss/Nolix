/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.forargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForNameCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ForNameCaptorTest {
  @Test
  void testCase_forName_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ForNameCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.forName("name"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_forName_whenHasSuccessor() {
    // define test parameters
    final var name = "name";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForNameCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forName(name);

    // verify
    assertThat(testUnit.getName()).isEqualTo(name);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getName_whenDoesNotHaveName() {
    // setup
    final var testUnit = new ForNameCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getName).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
