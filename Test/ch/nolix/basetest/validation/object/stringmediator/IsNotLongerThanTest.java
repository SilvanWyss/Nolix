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
final class IsNotLongerThanTest {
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
}
