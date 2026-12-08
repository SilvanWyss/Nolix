/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.base.absoluteorrelativeint;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.webgui.base.AbsoluteOrRelativeInt;

/**
 * @author Silvan Wyss
 */
final class GetValueRelativeToHundredPercentValueTest {
  @Test
  void testCase_getValueRelativeToHundredPercentValue_whenIsAbsolute() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withIntValue(500);

    // execute
    final var result = testUnit.getValueRelativeToHundredPercentValue(200);

    // verify
    assertThat(result).isEqualTo(500);
  }

  @Test
  void testCase_getValueRelativeToHundredPercentValue_whenIsAbsoluteAndTheGivenHundredPercentValueIsZero() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withIntValue(500);

    // execute
    final var result = testUnit.getValueRelativeToHundredPercentValue(0);

    // verify
    assertThat(result).isEqualTo(500);
  }

  @Test
  void testCase_getValueRelativeToHundredPercentValue_whenIsRelative() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withPercentage(0.2);

    // execute
    final var result = testUnit.getValueRelativeToHundredPercentValue(200);

    // verify
    assertThat(result).isEqualTo(40);
  }

  @Test
  void testCase_getValueRelativeToHundredPercentValue_whenIsRelativeAndTheGivenHundredPercentValueIsZero() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withPercentage(0.2);

    // execute
    final var result = testUnit.getValueRelativeToHundredPercentValue(0);

    // verify
    assertThat(result).isEqualTo(0);
  }
}
