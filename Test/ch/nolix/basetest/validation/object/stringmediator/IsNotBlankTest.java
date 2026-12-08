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
final class IsNotBlankTest {
  @Test
  void testCase_isNotBlank_whenGivenArgumentConsistsOfALetter() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("a", "string");

    // execute & verify
    assertThatRunning(testUnit::isNotBlank).doesNotThrowException();
  }

  @Test
  void testCase_isNotBlank_whenGivenArgumentConsistsOfASpace() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName(" ", "string");

    // execute & verify
    assertThatRunning(testUnit::isNotBlank)
      .throwsException()
      .ofType(InvalidArgumentException.class);
  }

  @Test
  void testCase_isNotBlank_whenGivenArgumentIsEmpty() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("", "string");

    // execute & verify
    assertThatRunning(testUnit::isNotBlank)
      .throwsException()
      .ofType(InvalidArgumentException.class);
  }

  @Test
  void testCase_isNotBlank_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName(null, "string");

    // execute & verify
    assertThatRunning(testUnit::isNotBlank)
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given string is null.");
  }
}
