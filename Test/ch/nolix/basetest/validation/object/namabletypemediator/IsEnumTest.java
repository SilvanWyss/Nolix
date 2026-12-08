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
import ch.nolix.baseapi.programcontrol.processproperty.WriteMode;

/**
 * @author Silvan Wyss
 */
final class IsEnumTest {
  @Test
  void testCase_isEnum_whenGivenArgumentIsAClass() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(ArrayList.class);

    // execute & verify
    assertThatRunning(testUnit::isEnum)
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given type 'class java.util.ArrayList' is not an enum.");
  }

  @Test
  void testCase_isEnum_whenGivenArgumentIsAnEnum() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(WriteMode.class);

    // execute & verify
    assertThatRunning(testUnit::isEnum).doesNotThrowException();
  }

  @Test
  void testCase_isEnum_whenGivenArgumentIsAnInterface() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(Iterable.class);

    // execute & verify
    assertThatRunning(testUnit::isEnum)
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given type 'interface java.lang.Iterable' is not an enum.");
  }

  @Test
  void testCase_isEnum_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(null);

    // execute & verify
    assertThatRunning(testUnit::isEnum)
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given type is null.");
  }
}
