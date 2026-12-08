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
final class IsBlankTest {
  @Test
  void testCase_isBlank_whenHasHeaderOnly() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("a");

    // execute
    final var result = testUnit.isBlank();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isBlank_whenIsBlank() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("");

    // execute
    final var result = testUnit.isBlank();

    // verify
    assertThat(result).isTrue();
  }
}
