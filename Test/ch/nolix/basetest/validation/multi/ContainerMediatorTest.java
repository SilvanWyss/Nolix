/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.validation.multi;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.function.Predicate;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.validation.object.NamableIterableMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class ContainerMediatorTest {
  @Test
  void testCase_contains_whenGivenArgumentContainsAWantedElement() {
    // setup
    final var list = ImmutableList.withElements("ax", "ax", "bx", "bx", "cx", "cx", "dx", "dx");
    final var testUnit = NamableIterableMediator.forArgument(list);

    // execute & verify
    assertThatRunning(() -> testUnit.contains(e -> e.startsWith("c"))).doesNotThrowException();
  }

  @Test
  void testCase_contains_whenGivenArgumentDoesNotContainAWantedElement() {
    // setup
    final var list = ImmutableList.withElements("ax", "ax", "bx", "bx", "cx", "cx", "dx", "dx");
    final var testUnit = NamableIterableMediator.forArgument(list);

    // execute & verify
    assertThatRunning(() -> testUnit.contains(e -> e.startsWith("e")))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage(
        "The given ImmutableList 'ax,ax,bx,bx,cx,cx,dx,dx' does not contain "
        + "an element that fulfils the given condition.");
  }

  @Test
  void testCase_contains_whenGivenConditionIsNull() {
    // setup
    final var list = ImmutableList.withElements("ax", "ax", "bx", "bx", "cx", "cx", "dx", "dx");
    final Predicate<String> condition = null;
    final var testUnit = NamableIterableMediator.forArgument(list);

    // execute & verify
    assertThatRunning(() -> testUnit.contains(condition))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given condition is null.");
  }
}
