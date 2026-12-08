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
final class FromStringTest {
  @Test
  void testCase_fromString_1A() {
    // execute
    final var result = Color.fromString("0x000000");

    // verify
    assertThat(result.toHexadecimalString()).isEqualTo("0x000000");
  }

  @Test
  void testCase_fromString_1B() {
    // execute
    final var result = Color.fromString("0xFFFFFF");

    // verify
    assertThat(result.toHexadecimalString()).isEqualTo("0xFFFFFF");
  }
}
