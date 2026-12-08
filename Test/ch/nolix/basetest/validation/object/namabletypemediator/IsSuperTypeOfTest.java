/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.object.namabletypemediator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import ch.nolix.base.validation.object.NamableTypeMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class IsSuperTypeOfTest {
  @Test
  void testCase_isSuperTypeOf_whenGivenArgumentIsASuperTypeOfTheGivenType() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(List.class);

    // execute & verify
    assertThatRunning(() -> testUnit.isSuperTypeOf(ArrayList.class)).doesNotThrowException();
  }

  @Test
  void testCase_isSuperTypeOf_whenGivenArgumentIsNotASuperTypeOfTheGivenType() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(List.class);

    // execute & verify
    assertThatRunning(() -> testUnit.isSuperTypeOf(Iterable.class))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given type 'interface java.util.List' is not a super type of java.lang.Iterable.");
  }
}
