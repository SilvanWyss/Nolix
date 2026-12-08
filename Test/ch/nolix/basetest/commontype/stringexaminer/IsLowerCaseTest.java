/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.stringexaminer;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.commontype.stringexaminer.StringExaminer;

/**
 * @author Silvan Wyss
 */
final class IsLowerCaseTest {
  @ParameterizedTest
  @CsvSource({
  "''", //
  "cheeseburger", //
  "cheeseburger_", //
  "cheesburger5", //
  "cheesburger§" //
  })
  void testCase_isLowerCase_whenGivenStringIsLowerCase(final String string) {
    // setup
    final var testUnit = new StringExaminer();

    // execute
    final var result = testUnit.isLowerCase(string);

    // verify
    assertThat(result).isTrue();
  }

  @ParameterizedTest
  @CsvSource({
  ",", //
  "Cheeseburger", //
  "CheeseBurger", //
  "Cheesburger5", //
  "Cheesburger§" //
  })
  void testCase_isLowerCase_whenGivenStringIsNotLowerCase(final String string) {
    // setup
    final var testUnit = new StringExaminer();

    // execute
    final var result = testUnit.isLowerCase(string);

    // verify
    assertThat(result).isFalse();
  }
}
