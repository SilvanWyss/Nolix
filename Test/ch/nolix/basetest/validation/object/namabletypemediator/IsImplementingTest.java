/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.namabletypemediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.NamableTypeMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsImplementingTest {
  @Test
  void testCase_isImplementing_whenGivenArgumentDoesNotImplementTheGivenInterface() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(String.class);

    // execute & verify
    assertThatRunning(() -> testUnit.isImplementing(Iterable.class))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given type 'class java.lang.String' does not implement java.lang.Iterable.");
  }

  @Test
  void testCase_isImplementing_whenGivenArgumentImplementsTheGivenInterface() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(ArrayList.class);

    // execute & verify
    assertThatRunning(() -> testUnit.isImplementing(Iterable.class)).doesNotThrowException();
  }

  @Test
  void testCase_isImplementing_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(null);

    // execute & verify
    assertThatRunning(() -> testUnit.isImplementing(Iterable.class))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given type is null.");
  }
}
