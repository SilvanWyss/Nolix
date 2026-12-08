/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.web.url;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.web.url.UrlTool;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class UrlToolTest {
  @ParameterizedTest
  @CsvSource({
  "http://nolix.ch, nolix.ch",
  "https://nolix.ch, nolix.ch",
  "http://www.nolix.ch, nolix.ch",
  "https://www.nolix.ch, nolix.ch",
  "www.nolix.ch, nolix.ch",
  "nolix.ch, nolix.ch"
  })
  void testCase_getDisplayTextForUrl_whenGivenUrlIsNotNull(final String url, final String expectedResult) {
    // setup
    final var testUnit = new UrlTool();

    // execute
    final var result = testUnit.getDisplayTextForUrl(url);

    // verify
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_getDisplayTextForUrl_whenGivenUrlIsNull() {
    // setup
    final var testUnit = new UrlTool();

    // execute & verify
    assertThatRunning(() -> testUnit.getDisplayTextForUrl(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given url is null.");
  }
}
