/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.withargumentcaptor.withnamecaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.withargumentcaptor.WithNameCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class WithNameTest {
  @Test
  void testCase_withName_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new WithNameCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.withName("john"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withName_whenHasSuccessor() {
    // define test parameters
    final var name = "john";

    // setup
    final var andNameCaptor = new WithNameCaptor<>();
    final var testUnit = new WithNameCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.withName(name);

    // verify
    assertThat(testUnit.getName()).isEqualTo(name);
    assertThat(result).is(andNameCaptor);
  }
}
