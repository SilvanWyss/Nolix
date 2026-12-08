/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.stringmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.StringMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsNotEmptyTest {
  @Test
  void testCase_isNotEmpty_whenGivenArgumentConsistsOfALetter() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("a", "string");

    // execute & verify
    assertThatRunning(testUnit::isNotEmpty).doesNotThrowException();
  }

  @Test
  void testCase_isNotEmpty_whenGivenArgumentConsistsOfASpace() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName(" ", "string");

    // execute & verify
    assertThatRunning(testUnit::isNotEmpty).doesNotThrowException();
  }

  @Test
  void testCase_isNotEmpty_whenGivenArgumentIsEmpty() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("", "string");

    // execute & verify
    assertThatRunning(testUnit::isNotEmpty)
      .throwsException()
      .ofType(EmptyArgumentException.class)
      .withMessage("The given string is empty.");
  }

  @Test
  void testCase_isNotEmpty_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName(null, "string");

    // execute & verify
    assertThatRunning(testUnit::isNotEmpty)
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given string is null.");
  }
}
