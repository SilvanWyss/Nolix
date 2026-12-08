/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.primitive.doublemediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.validation.primitive.DoubleMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.SmallerArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsNotSmallerThanTest {
  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001, 0.0, 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isNotSmallerThan_whenGivenArgumentIsNotSmallerThanTheChosenMin(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(() -> testUnit.isNotSmallerThan(-1000.0)).doesNotThrowException();
  }

  @ParameterizedTest
  @ValueSource(doubles = { -1000.0, -1.5, -1.0, -0.5, -0.001, 0.0, 0.001, 0.5, 1.0, 1.5, 1000.0 })
  void testCase_isNotSmallerThan_whenGivenArgumentIsSmallerThanTheChosenMin(final double argument) {
    // setup
    final var testUnit = DoubleMediator.forArgumentAndArgumentName(argument, "argument");

    // execute & verify
    assertThatRunning(() -> testUnit.isNotSmallerThan(1001.0))
      .throwsException()
      .ofType(SmallerArgumentException.class)
      .withMessageThatMatches("The given argument '" + argument + "' is smaller than 1001.0.");
  }
}
