/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute.headerholder;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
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
}
