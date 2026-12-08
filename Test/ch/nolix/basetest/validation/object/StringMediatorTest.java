/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.StringMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonEmptyArgumentException;

/**
 * @author Silvan Wyss
 */
final class StringMediatorTest {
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

  @Test
  void testCase_isNotLongerThan_whenTheArgumentHasTheMaxLength() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("lorem ipsu", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.isNotLongerThan(10)).doesNotThrowException();
  }

  @Test
  void testCase_isNotLongerThan_whenTheArgumentIsLongerThanTheMaxLength() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("lorem ipsum dolor",
      "string");

    // execute & verify
    assertThatRunning(() -> testUnit.isNotLongerThan(10))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given string 'lorem ipsum dolor' is longer than 10.");
  }

  @Test
  void testCase_isNotLongerThan_whenTheArgumentIsShorterThanTheMaxLength() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("lorem", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.isNotLongerThan(10)).doesNotThrowException();
  }

  @Test
  void testCase_matches_whenGivenArgumentDoesNotMatch() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("lorem", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.matches("...."))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given string 'lorem' does not match the regular expression '....'.");
  }

  @Test
  void testCase_matches_whenGivenArgumentMatches() {
    // setup
    final var testUnit = StringMediator.forArgumentAndArgumentName("lore", "string");

    // execute & verify
    assertThatRunning(() -> testUnit.matches("....")).doesNotThrowException();
  }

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
