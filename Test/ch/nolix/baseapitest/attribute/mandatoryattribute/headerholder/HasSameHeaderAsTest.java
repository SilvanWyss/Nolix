/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute.headerholder;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.mandatoryattribute.HeaderHolder;

/**
 * @author Silvan Wyss
 */
final class HasSameHeaderAsTest {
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
