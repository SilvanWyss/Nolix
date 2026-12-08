/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.mandatoryattribute.HeaderHolder;

/**
 * @author Silvan Wyss
 */
final class HeaderHolderTest {
  @Test
  void testCase_getHeaderInSingleQuotes() {
    // setup
    final var testUnit = Mockito.mock(HeaderHolder.class);
    Mockito.when(testUnit.getHeaderInSingleQuotes()).thenCallRealMethod();
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.getHeaderInSingleQuotes();

    // verify
    assertThat(result).isEqualTo("'header'");
  }

  @Test
  void testCase_hasHeader_whenDoesNotHaveTheGivenHeader() {
    // setup
    final var testUnit = Mockito.mock(HeaderHolder.class);
    Mockito.when(testUnit.hasHeader(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.hasHeader("Header");

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasHeader_whenHasTheGivenHeader() {
    // setup
    final var testUnit = Mockito.mock(HeaderHolder.class);
    Mockito.when(testUnit.hasHeader(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.hasHeader("header");

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_hasSameHeaderAs_whenDoesNotHaveTheSameHeader() {
    // setup step 1: create headerHolderMock
    final var headerHolderMock = Mockito.mock(HeaderHolder.class);
    Mockito.when(headerHolderMock.getHeader()).thenReturn("Header");

    // setup step 2: create testUnit
    final var testUnit = Mockito.mock(HeaderHolder.class);
    Mockito.when(testUnit.hasSameHeaderAs(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.hasSameHeaderAs(headerHolderMock);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasSameHeaderAs_whenHasTheSameHeader() {
    // setup step 1: create headerHolderMock
    final var headerHolderMock = Mockito.mock(HeaderHolder.class);
    Mockito.when(headerHolderMock.getHeader()).thenReturn("header");

    // setup step 2: create testUnit
    final var testUnit = Mockito.mock(HeaderHolder.class);
    Mockito.when(testUnit.hasSameHeaderAs(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getHeader()).thenReturn("header");

    // execute
    final var result = testUnit.hasSameHeaderAs(headerHolderMock);

    // verify
    assertThat(result).isTrue();
  }
}
