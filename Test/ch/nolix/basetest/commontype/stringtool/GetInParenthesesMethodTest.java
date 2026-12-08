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
final class GetInParenthesesMethodTest {
  @ParameterizedTest
  @CsvSource({
  "'', '()'", //
  "zebra, (zebra)", //
  "lorem ipsum, (lorem ipsum)" //
  })
  void testCase_getInParentheses_when1StringIsGiven(final String string, final String expectedResult) {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.getInParentheses(string);

    // verify
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_getInParentheses_when3StringsAreGiven() {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.getInParentheses("antelope", "baboon", "elephant");

    // verify
    assertThat(result).isEqualTo("(antelope,baboon,elephant)");
  }

  @Test
  void testCase_getInParentheses_whenGivenObjectIsNull() {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.getInParentheses(null, null, null);

    // verify
    assertThat(result).isEqualTo("(null,null,null)");
  }

  @Test
  void testCase_getInParentheses_whenOneOfGivenStringsIsNull() {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.getInParentheses("antelope", null, "elephant");

    // verify
    assertThat(result).isEqualTo("(antelope,null,elephant)");
  }
}
