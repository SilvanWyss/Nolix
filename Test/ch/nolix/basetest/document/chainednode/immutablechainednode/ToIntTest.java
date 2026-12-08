/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.chainednode.immutablechainednode;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnrepresentingArgumentException;

/**
 * @author Silvan Wyss
 */
final class ToIntTest {
  @Test
  void testCase_toInt_whenDoesNotRepresentInt_A1() {
    // setup
    final var testUnit = ImmutableChainedNode.EMPTY_CHAINED_NODE;

    // execute & verify
    assertThatRunning(testUnit::toInt)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given ImmutableChainedNode does not represent an Integer.");
  }

  @Test
  void testCase_toInt_whenDoesNotRepresentInt_A2() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("100(x)");

    // execute & verify
    assertThatRunning(testUnit::toInt)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given ImmutableChainedNode '100(x)' does not represent an Integer.");
  }

  @Test
  void testCase_toInt_whenRepresentsNegativeInt() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("-100");

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(-100);
  }

  @Test
  void testCase_toInt_whenRepresentsPositiveInt() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("100");

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(100);
  }

  @Test
  void testCase_toInt_whenRepresentsZeroInt() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("0");

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(0);
  }
}
