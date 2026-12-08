/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.stringmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.StringMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class MatchesTest {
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
}
