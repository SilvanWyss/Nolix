/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.programcontrol.function.functioncatalog;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.foundation.util.FunctionService;

/**
 * @author Silvan Wyss
 */
final class GetStringRepresentationOfTest {
  @Test
  void testCase_getStringRepresentationOf_whenAnIntIsGiven() {
    // execute
    final var result = FunctionService.getStringRepresentationOf(2500);

    // verify
    assertThat(result).isEqualTo("2500");
  }

  @Test
  void testCase_getStringRepresentationOf_whenAStringIsGiven() {
    // execute
    final var result = FunctionService.getStringRepresentationOf("Lorem ipsum");

    // verify
    assertThat(result).isEqualTo("Lorem ipsum");
  }

  @Test
  void testCase_getStringRepresentationOf_whenNullIsGiven() {
    // execute
    final var result = FunctionService.getStringRepresentationOf(null);

    // verify
    assertThat(result).isEqualTo("null");
  }
}
