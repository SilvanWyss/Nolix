/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.vectortest;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.math.algebra.Vector;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsOutOfRangeException;

/**
 * @author Silvan Wyss
 */
final class GetValueAtOneBasedIndexMethodTest {
  @ParameterizedTest
  @CsvSource({
  "1, 2.0",
  "2, 5.0",
  "3, 10.0",
  "4, -3.0",
  "5, -8.0",
  "6, 0.0"
  })
  void testCase_getValueAtOneBasedIndex_whenGivenOneBasedIndexIsInRange(
    final int oneBasedIndex,
    final double expectedValue) {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.getValueAtOneBasedIndex(oneBasedIndex);

    // verify
    assertThat(result).isEqualTo(expectedValue);
  }

  @ParameterizedTest
  @CsvSource({ "-1", "0", "7", "8"
  })
  void testCase_getValueAtOneBasedIndex_whenGivenOneBasedIndexIsOutOfRange(final int oneBasedIndex) {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute & verify
    assertThatRunning(() -> testUnit.getValueAtOneBasedIndex(oneBasedIndex))
      .throwsException()
      .ofType(ArgumentIsOutOfRangeException.class)
      .withMessage("The given 1-based index '" + oneBasedIndex + "' is not in [1, 6].");
  }
}
