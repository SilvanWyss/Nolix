/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.longmediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsEqualToTest {
  @Test
  void testCase_isEqualTo_whenGivenArgumenIsBiggerThanTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 10);

    // execute & verify
    assertThatRunning(() -> testUnit.isEqualTo(9))
      .throwsException()
      .ofType(UnequalArgumentException.class);
  }

  @Test
  void testCase_isEqualTo_whenGivenArgumentEqualsTheGivenValue() {
    // setup
    final var testUnit = LongMediator.forArgumentNameAndArgument("value", 10);

    // execute & verify
    assertThatRunning(() -> testUnit.isEqualTo(10)).doesNotThrowException();
  }
}
