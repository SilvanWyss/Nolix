/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.style.model.selectingstyle;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.style.model.SelectingStyle;

/**
 * @author Silvan Wyss
 */
final class SelectingStyleTest {
  @Test
  void testCase_selectsChildElements() {
    // setup
    final var testUnit = SelectingStyle.EMPTY;

    // execute
    final var result = testUnit.selectsChildElements();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_skipsChildElements() {
    // setup
    final var testUnit = SelectingStyle.EMPTY;

    // execute
    final var result = testUnit.skipsChildElements();

    // verify
    assertThat(result).isTrue();
  }
}
