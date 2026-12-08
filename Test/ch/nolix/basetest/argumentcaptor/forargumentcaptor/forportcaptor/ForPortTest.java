/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.forargumentcaptor.forportcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPortCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForPortCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ForPortTest {
  @Test
  void testCase_forPort_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ForPortCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.forPort(8080))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_forPort_whenHasSuccessor() {
    // define test parameters
    final var port = 8080;

    // setup
    final var andPortCaptor = new AndPortCaptor<>();
    final var testUnit = new ForPortCaptor<>(andPortCaptor);

    // execute
    final var result = testUnit.forPort(port);

    // verify
    assertThat(testUnit.getPort()).isEqualTo(port);
    assertThat(result).is(andPortCaptor);
  }
}
