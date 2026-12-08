/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.websocket.unsignedbyte;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.websocket.UnsignedByte;

/**
 * @author Silvan Wyss
 */
final class ToStringTest {
  @Test
  void testCase_toString_1A() {
    // setup
    final var testUnit = UnsignedByte.withBits(0, 0, 0, 0, 0, 0, 0, 0);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("00000000");
  }

  @Test
  void testCase_toString_1B() {
    // setup
    final var testUnit = UnsignedByte.withBits(0, 0, 0, 0, 0, 1, 1, 1);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("00000111");
  }

  @Test
  void testCase_toString_1C() {
    // setup
    final var testUnit = UnsignedByte.withBits(1, 1, 1, 0, 0, 0, 0, 0);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("11100000");
  }

  @Test
  void testCase_toString_1D() {
    // setup
    final var testUnit = UnsignedByte.withBits(1, 1, 1, 1, 1, 1, 1, 1);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("11111111");
  }
}
