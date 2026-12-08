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
final class IsSmallerThanTest {
  @Test
  void testCase_isSmallerThan_whenGivenArgumentEqualsTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 100);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThan(100))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given value '100' is not smaller than 100.");
  }

  @Test
  void testCase_isSmallerThan_whenGivenArgumentIsBiggerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 120);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThan(100))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given value '120' is not smaller than 100.");
  }

  @Test
  void testCase_isSmallerThan_whenGivenArgumentIsSmallerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 20);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThan(100)).doesNotThrowException();
  }
}
