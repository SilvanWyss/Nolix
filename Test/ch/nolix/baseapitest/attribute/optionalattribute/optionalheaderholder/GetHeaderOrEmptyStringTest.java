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
final class GetHeaderOrEmptyStringTest {
  @Test
  void testCase_getHeaderOrEmptyString_whenDoesNotHaveAHeader() {
    // setup
    final var testUnit = Mockito.mock(OptionalHeaderHolder.class);
    Mockito.when(testUnit.getHeaderOrEmptyString()).thenCallRealMethod();
    Mockito.when(testUnit.hasHeader()).thenReturn(false);

    // execute
    final var result = testUnit.getHeaderOrEmptyString();

    // verify
    assertThat(result).isEmpty();
  }

  @Test
  void testCase_getHeaderOrEmptyString_whenHasAHeader() {
    // setup
    final var testUnit = Mockito.mock(OptionalHeaderHolder.class);
    Mockito.when(testUnit.getHeaderOrEmptyString()).thenCallRealMethod();
    Mockito.when(testUnit.hasHeader()).thenReturn(true);
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.getHeaderOrEmptyString();

    // verify
    assertThat(result).isEqualTo("header");
  }
}
