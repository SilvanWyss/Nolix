/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.stringmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.StringMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonEmptyArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsEmptyTest {
  @Test
  void testCase_isEmpty_whenGivenArgumentConsistsOfASpace() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName(" ", "string");

    // execute & verify
    assertThatRunning(testUnit::isEmpty)
      .throwsException()
      .ofType(NonEmptyArgumentException.class)
      .withMessage("The given string is not empty.");
  }

  @Test
  void testCase_isEmpty_whenGivenArgumentConsistsOfLetters() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("aaa", "string");

    // execute & verify
    assertThatRunning(testUnit::isEmpty)
      .throwsException()
      .ofType(NonEmptyArgumentException.class)
      .withMessage("The given string 'aaa' is not empty.");
  }

  @Test
  void testCase_isEmpty_whenGivenArgumentIsEmpty() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("", "string");

    // execute & verify
    assertThatRunning(testUnit::isEmpty).doesNotThrowException();
  }

  @Test
  void testCase_isEmpty_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName(null, "string");

    // execute & verify
    assertThatRunning(testUnit::isEmpty)
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given string is null.");
  }
}
