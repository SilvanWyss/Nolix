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
final class UnsignedByteTest {
  @Test
  void testCase_toByte() {
    for (var i = 0; i <= 255; i++) {
      // setup
      final var testUnit = UnsignedByte.fromNumber(i);

      // execute
      final var result = testUnit.toByte();

      // verify
      assertThat(result).isEqualTo(i - 128);
    }
  }
}
