/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.node;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.ImmutableNode;

/**
 * @author Silvan Wyss
 */
final class WithNewHeaderTest {
  @Test
  void testCase_withNewHeader_1A() {
    // setup
    final var testUnit = ImmutableNode.fromString("a(x,y)");

    // execute
    final var result = testUnit.withNewHeader("b");

    // verify
    assertThat(result).hasStringRepresentation("b(x,y)");
  }

  @Test
  void testCase_withNewHeader_1B() {
    // setup
    final var testUnit = ImmutableNode.fromString("(x,y)");

    // execute
    final var result = testUnit.withNewHeader("a");

    // verify
    assertThat(result).hasStringRepresentation("a(x,y)");
  }

  @Test
  void testCase_withNewHeader_1C() {
    // setup
    final var testUnit = ImmutableNode.fromString("a");

    // execute
    final var result = testUnit.withNewHeader("b");

    // verify
    assertThat(result).hasStringRepresentation("b");
  }
}
