/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.stringmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.StringMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;

/**
 * @author Silvan Wyss
 */
final class HasLengthTest {
  @Test
  void testCase_hasLength_whenGivenArgumentHasTheGivenLength() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("aaaa", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.hasLength(4)).doesNotThrowException();
  }

  @Test
  void testCase_hasLength_whenGivenArgumentIsLongerThanTheGivenLength() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("aaaaa", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.hasLength(4))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given string 'aaaaa' does not have the length 4.");
  }

  @Test
  void testCase_hasLength_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName(null, "string");

    // execute & verify
    assertThatRunning(() -> testUnit.hasLength(4))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given string is null.");
  }

  @Test
  void testCase_hasLength_whenGivenArgumentIsShorterThanTheGivenLength() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("aaa", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.hasLength(4))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given string 'aaa' does not have the length 4.");
  }

  @Test
  void testCase_hasLength_whenGivenLengthIsNegative() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("aaa", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.hasLength(-1))
      .throwsException()
      .ofType(NegativeArgumentException.class)
      .withMessage("The given length '-1' is negative.");
  }
}
