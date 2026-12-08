/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.namabletypemediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.List;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.NamableTypeMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsAbstractTest {
  @Test
  void testCase_isAbstract_whenGivenArgumentIsAbstract() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(List.class);

    // execute & verify
    assertThatRunning(testUnit::isAbstract).doesNotThrowException();
  }

  @Test
  void testCase_isAbstract_whenGivenArgumentIsNotAbstract() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(String.class);

    // execute & verify
    assertThatRunning(testUnit::isAbstract)
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given type 'class java.lang.String' is not abstract.");
  }

  @Test
  void testCase_isAbstract_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(null);

    // execute & verify
    assertThatRunning(testUnit::isAbstract)
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given type is null.");
  }
}
