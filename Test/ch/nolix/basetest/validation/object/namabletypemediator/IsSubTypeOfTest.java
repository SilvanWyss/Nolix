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
final class IsSubTypeOfTest {
  @Test
  void testCase_isSubTypeOf_whenGivenArgumentIsASubTypeOfTheGivenType() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(List.class);

    // execute & verify
    assertThatRunning(() -> testUnit.isSubTypeOf(Iterable.class)).doesNotThrowException();
  }

  @Test
  void testCase_isSubTypeOf_whenGivenArgumentIsNotASubTypeOfTheGivenType() {
    // setup
    final var testUnit = NamableTypeMediator.forArgument(List.class);

    // execute & verify
    assertThatRunning(() -> testUnit.isSubTypeOf(ArrayList.class))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given type 'interface java.util.List' is not a sub type of java.util.ArrayList.");
  }
}
