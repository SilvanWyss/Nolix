/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor.andportcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPortCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AndPortTest {
  @Test
  void testCase_andPort_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new AndPortCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andPort(8000))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andPort_whenHasSuccessor() {
    // define test parameters
    final var port = 8000;

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andPort(port);

    // verify
    assertThat(testUnit.getPort()).isEqualTo(port);
    assertThat(result).is(andNameCaptor);
  }
}
