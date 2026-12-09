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
final class ToIntTest {
  @Test
  void testCase_toInt_1a() {
    // setup
    final var testUnit = UnsignedByte.withBits(0, 0, 0, 0, 0, 0, 0, 0);

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(0);
  }

  @Test
  void testCase_toInt_1b() {
    // setup
    final var testUnit = UnsignedByte.withBits(0, 0, 0, 0, 0, 1, 1, 1);

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(7);
  }

  @Test
  void testCase_toInt_1c() {
    // setup
    final var testUnit = UnsignedByte.withBits(1, 1, 1, 0, 0, 0, 0, 0);

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(224);
  }

  @Test
  void testCase_toInt_1d() {
    // setup
    final var testUnit = UnsignedByte.withBits(1, 1, 1, 1, 1, 1, 1, 1);

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(255);
  }
}
