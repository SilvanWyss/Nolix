/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.stringtool;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.commontype.stringtool.StringToolUnit;

/**
 * @author Silvan Wyss
 */
final class GetInBracesTest {
  @ParameterizedTest
  @CsvSource({
  "'', '{}'", //
  "zebra, {zebra}" //
  })
  void testCase_getInBraces(final String string, final String expectedResult) {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.getInBraces(string);

    // verify
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_getInBraces_whenGivenObjectIsNull() {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.getInBraces(null);

    // verify
    assertThat(result).isEqualTo("{null}");
  }
}
