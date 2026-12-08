/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.optionalattribute.optionalheaderholder;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.optionalattribute.OptionalHeaderHolder;

/**
 * @author Silvan Wyss
 */
final class HasHeaderTest {
  @Test
  void testCase_hasHeader_whenDoesNotHaveAHeader() {
    // setup
    final var testUnit = Mockito.mock(OptionalHeaderHolder.class);
    Mockito.when(testUnit.hasHeader(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.hasHeader()).thenReturn(false);

    // execute
    final var result = testUnit.hasHeader("header");

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasHeader_whenHasAnotherHeader() {
    // setup
    final var testUnit = Mockito.mock(OptionalHeaderHolder.class);
    Mockito.when(testUnit.hasHeader(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.hasHeader()).thenReturn(true);
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.hasHeader("Header");

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasHeader_whenHasTheGivenHeader() {
    // setup
    final var testUnit = Mockito.mock(OptionalHeaderHolder.class);
    Mockito.when(testUnit.hasHeader(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.hasHeader()).thenReturn(true);
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.hasHeader("header");

    // verify
    assertThat(result).isTrue();
  }
}
