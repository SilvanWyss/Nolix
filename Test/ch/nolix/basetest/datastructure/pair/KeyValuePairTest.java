/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.pair;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.pair.KeyValuePair;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class KeyValuePairTest {
  @Test
  void testCase_toString() {
    // test parameters
    final var key = "France";
    final var value = "Paris";

    // execute
    final var result = KeyValuePair.withKeyAndValue(key, value);

    // verify
    assertThat(result).hasStringRepresentation("(France;Paris)");
  }

  @Test
  void testCase_withKeyAndValue() {
    // test parameters
    final var key = "France";
    final var value = "Paris";

    // execute
    final var result = KeyValuePair.withKeyAndValue(key, value);

    // verify
    assertThat(result.getKey()).is(key);
    assertThat(result.getStoredValue()).is(value);
  }

  @Test
  void testCase_withKeyAndValue_whenGivenKeyIsNull() {
    // test parameters
    final String key = null;
    final String value = "Paris";

    // execute & verify
    assertThatRunning(() -> KeyValuePair.withKeyAndValue(key, value))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given key is null.");
  }

  @Test
  void testCase_withKeyAndValue_whenGivenValueIsNull() {
    // test parameters
    final String key = "France";
    final String value = null;

    // execute & verify
    assertThatRunning(() -> KeyValuePair.withKeyAndValue(key, value))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given value is null.");
  }
}
