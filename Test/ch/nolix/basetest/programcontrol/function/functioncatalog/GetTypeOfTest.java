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
final class GetTypeOfTest {
  @Test
  void testCase_getTypeOf_whenIntIsGiven() {
    // execute
    final var result = FunctionService.getTypeOf(2500);

    // verify
    assertThat(result).is(Integer.class);
  }

  @Test
  void testCase_getTypeOf_whenStringIsGiven() {
    // execute
    final var result = FunctionService.getTypeOf("");

    // verify
    assertThat(result).is(String.class);
  }
}
