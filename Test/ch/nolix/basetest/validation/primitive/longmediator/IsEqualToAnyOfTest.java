/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.longmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsEqualToAnyOfTest {
  @Test
  void testCase_isEqualToAnyOf_whenGivenArgumentDoesNotEqualAny() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 10);

    // execute
    assertThatRunning(() -> testUnit.isEqualToAnyOf(15, 20, 25, 30))
      .throwsException()
      .ofType(InvalidArgumentException.class);
  }

  @Test
  void testCase_isEqualToAnyOf_whenGivenArgumentEqualsAny() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 10);

    // execute
    assertThatRunning(() -> testUnit.isEqualToAnyOf(5, 10, 15, 20)).doesNotThrowException();
  }
}
