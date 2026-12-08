/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath.closedinterval;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.system.math.bigdecimalmath.ClosedInterval;

/**
 * @author Silvan Wyss
 */
final class WithMinAndMaxTest {
  @Test
  void testCase_withMinAndMax_whenGivenMaxIsNull() {
    // execute & verify
    assertThatRunning(() -> ClosedInterval.withMinAndMax(BigDecimal.valueOf(1.0), null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given maximum is null.");
  }

  @Test
  void testCase_withMinAndMax_whenGivenMinIsNull() {
    // execute & verify
    assertThatRunning(() -> ClosedInterval.withMinAndMax(null, BigDecimal.valueOf(1.0)))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given minimum is null.");
  }
}
