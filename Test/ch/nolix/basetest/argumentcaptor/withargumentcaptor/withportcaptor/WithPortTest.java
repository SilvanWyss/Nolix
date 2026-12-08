/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.withargumentcaptor.withportcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPortCaptor;
import ch.nolix.base.argumentcaptor.withargumentcaptor.WithPortCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class WithPortTest {
  @Test
  void testCase_withPort_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new WithPortCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.withPort(8080))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withPort_whenHasSuccessor() {
    // define test parameters
    final var port = 8080;

    // setup
    final var andPortCaptor = new AndPortCaptor<>();
    final var testUnit = new WithPortCaptor<>(andPortCaptor);

    // execute
    final var result = testUnit.withPort(port);

    // verify
    assertThat(testUnit.getPort()).isEqualTo(port);
    assertThat(result).is(andPortCaptor);
  }
}
