/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.graphic.color;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.graphic.color.X11ColorCatalog;

/**
 * @author Silvan Wyss
 */
final class GetColorNameOrHexadecimalStringTest {
  @Test
  void testCase_getColorNameOrHexadecimalString_1a() {
    // setup
    final var testUnit = X11ColorCatalog.ALICE_BLUE;

    // execute
    final var result = testUnit.getColorNameOrHexadecimalString();

    // verify
    assertThat(result).isEqualTo("AliceBlue");
  }

  @Test
  void testCase_getColorNameOrHexadecimalString_1b() {
    // setup
    final var testUnit = X11ColorCatalog.YELLOW_GREEN;

    // execute
    final var result = testUnit.getColorNameOrHexadecimalString();

    // verify
    assertThat(result).isEqualTo("YellowGreen");
  }
}
