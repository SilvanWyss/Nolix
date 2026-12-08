/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.characterexaminer;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.commontype.characterexaminer.CharacterExaminer;

/**
 * @author Silvan Wyss
 */
final class IsVisibleTest {
  @ParameterizedTest
  @ValueSource(chars = { 0, 32, ' ', '\t', '\n' })
  void testCase_isVisible_whenIsNotVisible(final char character) {
    // setup   
    final var testUnit = new CharacterExaminer();

    // execute
    final var result = testUnit.isVisible(character);

    // verify
    assertThat(result).isFalse();
  }

  @ParameterizedTest
  @ValueSource(chars = { 'A', 'a', 'X', 'x', '0', '9', '+', '/' })
  void testCase_isVisible_whenIsVisible(final char character) {
    // setup   
    final var testUnit = new CharacterExaminer();

    // execute
    final var result = testUnit.isVisible(character);

    // verify
    assertThat(result).isTrue();
  }
}
