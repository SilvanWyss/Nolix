/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.longmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsOutOfRangeException;

/**
 * @author Silvan Wyss
 */
final class IsBetweenTest {
  @ParameterizedTest
  @ValueSource(ints = {
  0, // The argument is the min.
  50, // The given argument is the midpoint.
  100 // The argument is the max.
  })
  void testCase_isBetween_whenGivenArgumentIsBetweenTheGivenMinAndMax(final int argument) {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", argument);

    // execute & verify
    assertThatRunning(() -> testUnit.isBetween(0, 100)).doesNotThrowException();
  }

  @Test
  void testCase_isBetween_whenGivenArgumentIsBiggerThanTheGivenMax() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 120);

    // execute & verify
    assertThatRunning(() -> testUnit.isBetween(0, 100))
      .throwsException()
      .ofType(ArgumentIsOutOfRangeException.class)
      .withMessage("The given value '120' is not in [0, 100].");
  }

  @Test
  void testCase_isBetween_whenGivenArgumentIsSmallerThanTheGivenMin() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", -20);

    // execute & verify
    assertThatRunning(() -> testUnit.isBetween(0, 100))
      .throwsException()
      .ofType(ArgumentIsOutOfRangeException.class)
      .withMessage("The given value '-20' is not in [0, 100].");
  }
}
