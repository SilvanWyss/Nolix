/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.element.property;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.foundation.util.FunctionService;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.system.element.valueproperty.ValueProperty;

/**
 * @author Silvan Wyss
 */
final class ValueTest {
  @Test
  void testCase_forInt() {
    // execute
    final var result = //
    ValueProperty.forIntWithNameAndDefaultValueAndSetter("amount", 0, FunctionService::takeObjectAndDoNothing);

    // verify
    assertThat(result.getName()).isEqualTo("amount");
    assertThat(result.containsAny()).isTrue();
  }

  @Test
  void testCase_setValue_whenGivenValueIsNull() {
    // setup
    final var testUnit = //
    ValueProperty.forStringWithNameAndDefaultValueAndSetter(
      "name",
      StringCatalog.EMPTY_STRING,
      FunctionService::takeObjectAndDoNothing);

    // setup verification
    assertThat(testUnit.containsAny()).isTrue();

    // execute & verify
    assertThatRunning(() -> testUnit.setValue(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given value is null.");

    // verify
    assertThat(testUnit.containsAny()).isTrue();
  }

  @Test
  void testCase_setValue_whenGivenValueIsValid() {
    // setup
    final var testUnit = //
    ValueProperty.forStringWithNameAndDefaultValueAndSetter(
      "name",
      StringCatalog.EMPTY_STRING,
      FunctionService::takeObjectAndDoNothing);

    // execute
    testUnit.setValue("Garfield");

    // verify
    assertThat(testUnit.containsAny()).isTrue();
    assertThat(testUnit.getStoredValue()).isEqualTo("Garfield");
  }
}
