/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.base.absoluteorrelativeint;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.system.webgui.base.AbsoluteOrRelativeInt;

/**
 * @author Silvan Wyss
 */
final class WithPercentageTest {
  @Test
  void testCase_withPercentage() {
    // execute
    final var result = AbsoluteOrRelativeInt.withPercentage(0.2);

    // verify
    assertThat(result.isRelative()).isTrue();
    assertThat(result.getPercentage()).isEqualTo(0.2);
  }

  @Test
  void testCase_withPercentage_whenGivenPercentageIsNegative() {
    // execute & verify
    assertThatRunning(() -> AbsoluteOrRelativeInt.withPercentage(-0.2))
      .throwsException()
      .ofType(NegativeArgumentException.class)
      .withMessage("The given percentage '-0.2' is negative.");
  }
}
