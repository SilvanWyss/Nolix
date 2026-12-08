/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.web.cssmodel;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.web.cssmodel.CssProperty;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class CssPropertyTest {
  @Test
  void testCase_toString() {
    // setup
    final var testUnit = CssProperty.withNameAndValue("width", "200px");

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("width: 200px;");
  }

  @Test
  void testCase_withNameAndValue() {
    // execute
    final var result = CssProperty.withNameAndValue("width", "200px");

    // verify
    assertThat(result.getName()).isEqualTo("width");
    assertThat(result.getValue()).isEqualTo("200px");
  }

  @Test
  void testCase_withNameAndValue_whenGivenNameIsNull() {
    // execute & verify
    assertThatRunning(() -> CssProperty.withNameAndValue(null, "200px"))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given name is null.");
  }

  @Test
  void testCase_withNameAndValue_whenGivenValueIsNull() {
    // setup
    final String value = null;

    // execute & verify
    assertThatRunning(() -> CssProperty.withNameAndValue("width", value))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given value is null.");
  }
}
