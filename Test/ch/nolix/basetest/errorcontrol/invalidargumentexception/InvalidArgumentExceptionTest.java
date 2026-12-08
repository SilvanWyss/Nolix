/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.errorcontrol.invalidargumentexception;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class InvalidArgumentExceptionTest {
  @Test
  void testCase_forArgument_whenArgumentIsANode() {
    // setup
    final var node = ImmutableNode.fromString("Parking(Slot(Id(A)),Slot(Id(B)))");

    // execute
    final var result = InvalidArgumentException.forArgument(node);

    // verify
    assertThat(result.getArgumentName()).isEqualTo("ImmutableNode");
    assertThat(result.getStoredArgument()).is(node);
    assertThat(result.getErrorPredicate()).isEqualTo("is not valid");
    assertThat(result.getMessage()).isEqualTo("The given ImmutableNode 'Parking(Slot(Id(A)),Slot(Id(B)))' is not valid.");
  }

  @Test
  void testCase_forArgument_whenArgumentIsNull() {
    // execute
    final var result = InvalidArgumentException.forArgument(null);

    // verify
    assertThat(result.getArgumentName()).isEqualTo("argument");
    assertThat(result.getStoredArgument()).isNull();
    assertThat(result.getErrorPredicate()).isEqualTo("is not valid");
    assertThat(result.getMessage()).isEqualTo("The given argument is not valid.");
  }

  @Test
  void testCase_forArgumentAndErrorPredicate() {
    // setup
    final var amount = BigDecimal.valueOf(10.5);

    // execute
    final var result = InvalidArgumentException.forArgumentAndErrorPredicate(amount, "is not a whole number");

    // verify
    assertThat(result.getArgumentName()).isEqualTo("BigDecimal");
    assertThat(result.getStoredArgument()).is(amount);
    assertThat(result.getErrorPredicate()).isEqualTo("is not a whole number");
    assertThat(result.getMessage()).isEqualTo("The given BigDecimal '10.5' is not a whole number.");
  }

  @Test
  void testCase_forArgumentNameAndArgumentAndErrorPredicate() {
    // setup
    final var amount = BigDecimal.valueOf(10.5);

    // execute
    final var result = InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
      amount,
      "amount",
      "is not a whole number");

    // verify
    assertThat(result.getArgumentName()).isEqualTo("amount");
    assertThat(result.getStoredArgument()).is(amount);
    assertThat(result.getErrorPredicate()).isEqualTo("is not a whole number");
    assertThat(result.getMessage()).isEqualTo("The given amount '10.5' is not a whole number.");
  }
}
