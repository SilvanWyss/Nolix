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
final class WithAlphaValueTest {
  @Test
  void testCase_withAlphaValue_1a() {
    // setup
    final var testUnit = Color.fromString("0x10203000");

    // execute
    final var result = testUnit.withAlphaValue(0);

    // verify
    assertThat(result.toHexadecimalString()).isEqualTo("0x10203000");
  }

  @Test
  void testCase_withAlphaValue_1b() {
    // setup
    final var testUnit = Color.fromString("0x10203000");

    // execute
    final var result = testUnit.withAlphaValue(160);

    // verify
    assertThat(result.toHexadecimalString()).isEqualTo("0x102030A0");
  }
}
