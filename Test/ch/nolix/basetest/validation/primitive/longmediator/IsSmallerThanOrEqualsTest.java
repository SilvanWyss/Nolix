/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.longmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.BiggerArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsSmallerThanOrEqualsTest {
  @Test
  void testCase_isSmallerThanOrEquals_whenGivenArgumentEqualsTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 100);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThanOrEquals(100)).doesNotThrowException();
  }

  @Test
  void testCase_isSmallerThanOrEquals_whenGivenArgumentIsBiggerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 120);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThanOrEquals(100))
      .throwsException()
      .ofType(BiggerArgumentException.class)
      .withMessage("The given value '120' is bigger than 100.");
  }

  @Test
  void testCase_isSmallerThanOrEquals_whenGivenArgumentIsSmallerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 20);

    // verify & execution
    assertThatRunning(() -> testUnit.isSmallerThanOrEquals(100)).doesNotThrowException();
  }
}
