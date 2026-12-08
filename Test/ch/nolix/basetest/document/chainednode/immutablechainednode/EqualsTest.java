/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.chainednode.immutablechainednode;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;

/**
 * @author Silvan Wyss
 */
final class EqualsTest {
  @Test
  void testCase_equals_whenIsBlankAndAnEqualChainedNodeIsGiven() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("");

    // execute
    final var result = testUnit.equals(ImmutableChainedNode.fromString(""));

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_equals_whenIsBlankAndAnUnequalChainedNodeIsGiven() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("");

    // execute
    final var result = testUnit.equals(ImmutableChainedNode.fromString("a"));

    // verify
    assertThat(result).isFalse();
  }
}
