/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.errorcontrol.invalidargumentexception;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class ForArgumentTest {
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
    assertThat(result.getMessage())
      .isEqualTo("The given ImmutableNode 'Parking(Slot(Id(A)),Slot(Id(B)))' is not valid.");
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
}
