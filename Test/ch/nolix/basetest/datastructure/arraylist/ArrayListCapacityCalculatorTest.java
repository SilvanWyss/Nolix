/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.arraylist;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.datastructure.arraylist.ArrayListCapacityCalculator;

/**
 * @author Silvan Wyss
 */
final class ArrayListCapacityCalculatorTest {
  @ParameterizedTest
  @CsvSource({
  "0, 0, 0", //
  "0, 1, 1", //
  "0, 1_000, 1_000", //
  "0, 1_001, 1_001", //
  "0, 1_000_000, 1_000_000", //
  "0, 1_000_001, 1_000_001", //
  "0, 1_000_000_000, 1_000_000_000", //
  "0, 1_000_000_001, 2_147_483_647", //
  "0, 2_000_000_000, 2_147_483_647", //
  "1_000, 300, 600", //
  "1_000, 301, 602", //
  "1_000, 999, 1_000", //
  "1_000, 1_000, 1_000", //
  "1_000, 1_001, 2_000", //
  "1_000, 1_000_000, 1_000_000", //
  "1_000, 1_000_001, 1_000_001", //
  "1_000, 1_000_000_000, 1_000_000_000", //
  "1_000, 1_000_000_001, 2_147_483_647", //
  "1_000, 2_000_000_000, 2_147_483_647", //
  "1_000_000, 300_000, 600_000", //
  "1_000_000, 300_001, 600_002", //
  "1_000_000, 999_999, 1_000_000", //
  "1_000_000, 1_000_000, 1_000_000", //
  "1_000_000, 1_000_001, 2_000_000", //
  "1_000_000, 1_000_000_000, 1_000_000_000", //
  "1_000_000, 1_000_000_001, 2_147_483_647", //
  "1_000_000, 2_000_000_000, 2_147_483_647" //
  })
  void testCase_calculateTargetCapacityForActualCapacityAndRequiredCapacity(
    final int actualCapacity,
    final int requiredCapacity,
    final int expectedResult) {
    // execute
    final var result = //
    ArrayListCapacityCalculator.calculateTargetCapacityForCurrentCapacityAndRequiredCapacity(
      actualCapacity,
      requiredCapacity);

    // verify
    assertThat(result).isEqualTo(expectedResult);
  }
}
