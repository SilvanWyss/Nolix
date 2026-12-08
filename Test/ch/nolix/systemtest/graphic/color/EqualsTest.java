/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.graphic.color;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.graphic.color.Color;

/**
 * @author Silvan Wyss
 */
final class EqualsTest {
  @Test
  void testCase_equals_whenGivenColorIsEqual() {
    // setup
    final var testUnit = Color.fromString("0x102030");
    final var color = Color.fromString("0x102030");

    // execute
    final var result = testUnit.equals(color);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_equals_whenGivenColorIsNotEqual() {
    // setup
    final var testUnit = Color.fromString("0x102030");
    final var color = Color.fromString("0x101010");

    // execute
    final var result = testUnit.equals(color);

    // verify
    assertThat(result).isFalse();
  }
}
