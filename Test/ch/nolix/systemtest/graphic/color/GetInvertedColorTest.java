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
final class GetInvertedColorTest {
  @Test
  void testCase_getInvertedColor_1a() {
    // setup
    final var testUnit = Color.fromLong(0x000000);

    // execute
    final var result = testUnit.getInvertedColor();

    // verify
    assertThat(result.toHexadecimalString()).isEqualTo("0xFFFFFF");
  }

  @Test
  void testCase_getInvertedColor_1b() {
    // setup
    final var testUnit = Color.fromLong(0xFFFFFF);

    // execute
    final var result = testUnit.getInvertedColor();

    // verify
    assertThat(result.toHexadecimalString()).isEqualTo("0x000000");
  }
}
