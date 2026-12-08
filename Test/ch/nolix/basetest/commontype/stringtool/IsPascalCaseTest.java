/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.stringtool;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.commontype.stringtool.StringTool;

/**
 * @author Silvan Wyss
 */
final class IsPascalCaseTest {
  @ParameterizedTest
  @CsvSource({
  ",", //
  "cursor", //
  "cursorIcon" //
  })
  void testCase_isPascalCase_whenGivenStringIsNotPascalCase(final String string) {
    // execute
    final var result = StringTool.isPascalCase(string);

    // verify
    assertThat(result).isFalse();
  }

  @ParameterizedTest
  @CsvSource({
  "''", //
  "Cursor", //
  "CursorIcon" //
  })
  void testCase_isPascalCase_whenGivenStringIsPascalCase(final String string) {
    // execute
    final var result = StringTool.isPascalCase(string);

    // verify
    assertThat(result).isTrue();
  }
}
