/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.stringtool;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.commontype.stringtool.StringToolUnit;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnrepresentingArgumentException;

/**
 * @author Silvan Wyss
 */
final class ToBooleanTest {
  @ParameterizedTest
  @CsvSource({
  "x", //
  "y", //
  "z", //
  "-1", //
  "+1", //
  "2", //
  "3", //
  "10" //
  })
  void testCase_toBoolean_whenGivenStringDoesNotRepresentABoolean(final String string) {
    // setup
    final var testUnit = new StringToolUnit();

    // execute & verify
    assertThatRunning(() -> testUnit.toBoolean(string))
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given String '" + string + "' does not represent a boolean.");
  }

  @ParameterizedTest
  @CsvSource({
  "0", //
  "F", //
  "FALSE", //
  "False", //
  "false" //
  })
  void testCase_toBoolean_whenGivenStringRepresentsFalse(final String string) {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.toBoolean(string);

    // verify
    assertThat(result).isFalse();
  }

  @ParameterizedTest
  @CsvSource({
  "1", //
  "T", //
  "TRUE", //
  "True", //
  "true" //
  })
  void testCase_toBoolean_whenGivenStringRepresentsTrue(final String string) {
    // setup
    final var testUnit = new StringToolUnit();

    // execute
    final var result = testUnit.toBoolean(string);

    // verify
    assertThat(result).isTrue();
  }
}
