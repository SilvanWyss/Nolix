/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.stringmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.StringMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class StartsWithTest {
  @Test
  void testCase_startsWith_whenGivenArgumentDoesNotStartWithTheGivenPrefix_1() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("Madagascar", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.startsWith("mada"))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given string 'Madagascar' does not start with the prefix 'mada'.");
  }

  @Test
  void testCase_startsWith_whenGivenArgumentDoesNotStartWithTheGivenPrefix_2() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("Madagascar", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.startsWith("Madu"))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given string 'Madagascar' does not start with the prefix 'Madu'.");
  }

  @Test
  void testCase_startsWith_whenGivenArgumentEqualsTheGivenPrefix() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("Madagascar", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.startsWith("Madagascar")).doesNotThrowException();
  }

  @Test
  void testCase_startsWith_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName(null, "string");

    // execute & verify
    assertThatRunning(() -> testUnit.startsWith("Mada"))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given string is null.");
  }

  @Test
  void testCase_startsWith_whenGivenArgumentStartWithTheGivenPrefix() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("Madagascar", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.startsWith("Mada")).doesNotThrowException();
  }
}
