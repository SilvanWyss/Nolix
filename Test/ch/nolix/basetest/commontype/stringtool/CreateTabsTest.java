/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.stringtool;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.commontype.stringtool.StringToolUnit;

/**
 * @author Silvan Wyss
 */
final class CreateTabsTest {
  @ParameterizedTest
  @CsvSource({
  "0, ''", //
  "1, '\t'", //
  "2, '\t\t'", //
  "3, '\t\t\t'", //
  "4, '\t\t\t\t'", //
  "5, '\t\t\t\t\t'", //
  "6, '\t\t\t\t\t\t'", //
  "7, '\t\t\t\t\t\t\t'", //
  "8, '\t\t\t\t\t\t\t\t'", //
  "9, '\t\t\t\t\t\t\t\t\t'", //
  "10, '\t\t\t\t\t\t\t\t\t\t'" //
  })
  void testCase_createTabs(final int tabCount, final String expectedResult) {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.createTabs(tabCount);

    // verify
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_createTabs_whenGivenTabCountIsNegative() {
    // setup
    final var testUnit = new StringToolUnit();

    // execute & verify
    assertThatRunning(() -> testUnit.createTabs(-1)).throwsException().ofType(RuntimeException.class);
  }
}
