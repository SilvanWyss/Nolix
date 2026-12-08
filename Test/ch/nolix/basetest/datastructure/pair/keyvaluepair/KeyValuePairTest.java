/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.pair.keyvaluepair;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.pair.KeyValuePair;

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
}
