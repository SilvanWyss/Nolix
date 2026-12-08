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
final class ToNodeTest {
  @Test
  void testCase_toNode_whenHasHeaderOnly() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("a");

    // execute
    final var result = testUnit.toNode();

    // verify
    assertThat(result).hasStringRepresentation("a");
  }

  @Test
  void testCase_toNode_whenHasNextNode() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("a.b");

    // execute & verify
    assertThatRunning(testUnit::toNode)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given ImmutableChainedNode 'a.b' does not represent a Node.");
  }

  @Test
  void testCase_toNode_whenIsBlank() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("");

    // execute
    final var result = testUnit.toNode();

    // verify
    assertThat(result).hasStringRepresentation("");
  }
}
