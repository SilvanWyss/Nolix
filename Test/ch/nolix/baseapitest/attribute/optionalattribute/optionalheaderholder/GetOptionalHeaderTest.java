/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.optionalattribute.optionalheaderholder;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.optionalattribute.OptionalHeaderHolder;

/**
 * @author Silvan Wyss
 */
final class GetOptionalHeaderTest {
  @Test
  void testCase_getOptionalHeader_whenDoesNotHaveAHeader() {
    // setup
    final var testUnit = Mockito.mock(OptionalHeaderHolder.class);
    Mockito.when(testUnit.getOptionalHeader()).thenCallRealMethod();
    Mockito.when(testUnit.hasHeader()).thenReturn(false);

    // execute
    final var result = testUnit.getOptionalHeader();

    // verify
    assertThat(result).isEmpty();
  }

  @Test
  void testCase_getOptionalHeader_whenHasAHeader() {
    // setup
    final var testUnit = Mockito.mock(OptionalHeaderHolder.class);
    Mockito.when(testUnit.getOptionalHeader()).thenCallRealMethod();
    Mockito.when(testUnit.hasHeader()).thenReturn(true);
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.getOptionalHeader();

    // verify
    assertThat(result).containsEqualObject("header");
  }
}
