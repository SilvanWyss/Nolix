/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.namabletypemediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.AbstractList;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.NamableTypeMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsConcreteTest {
  @Test
  void testCase_isConcrete_whenGivenArgumentIsConcrete() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(ArrayList.class);

    // execute & verify
    assertThatRunning(testUnit::isConcrete).doesNotThrowException();
  }

  @Test
  void testCase_isConcrete_whenGivenArgumentIsNotConcrete() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(AbstractList.class);

    // execute & verify
    assertThatRunning(testUnit::isConcrete)
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given type 'class java.util.AbstractList' is not concrete.");
  }

  @Test
  void testCase_isConcrete_whenGivenArgumentIsNull() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(null);

    // execute & verify
    assertThatRunning(testUnit::isConcrete)
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given type is null.");
  }
}
