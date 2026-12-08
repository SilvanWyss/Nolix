/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.chainednode.immutablechainednodecreation;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class WithHeaderTest {
  @Test
  void testCase_withHeader_whenHeaderIsGiven() {
    // execute
    final var result = ImmutableChainedNode.withHeader("a");

    // verify
    assertThat(result).hasStringRepresentation("a");
  }

  @Test
  void testCase_withHeader_whenNullHeaderIsGiven() {
    // execute & verify
    assertThatRunning(() -> ImmutableChainedNode.withHeader(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given header is null.");
  }
}
