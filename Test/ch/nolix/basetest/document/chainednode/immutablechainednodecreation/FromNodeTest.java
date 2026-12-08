/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.chainednode.immutablechainednodecreation;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;
import ch.nolix.base.document.node.ImmutableNode;

/**
 * @author Silvan Wyss
 */
final class FromNodeTest {
  @Test
  void testCase_fromNode_whenNodeHasHeaderOnly() {
    // setup
    final var node = ImmutableNode.withHeader("a");

    // execute
    final var result = ImmutableChainedNode.fromNode(node);

    // verify
    assertThat(result).hasStringRepresentation("a");
  }

  @Test
  void testCase_fromNode_whenNodeIsBlank() {
    // setup
    final var node = ImmutableNode.EMPTY_NODE;

    // setup verification
    assertThat(node.isBlank()).isTrue();

    // execute
    final var result = ImmutableChainedNode.fromNode(node);

    // verify
    assertThat(result).hasStringRepresentation("");
  }
}
