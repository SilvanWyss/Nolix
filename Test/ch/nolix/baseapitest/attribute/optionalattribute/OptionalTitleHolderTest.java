/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.optionalattribute;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.optionalattribute.OptionalTitleHolder;

/**
 * @author Silvan Wyss
 */
final class OptionalTitleHolderTest {
  @Test
  void testCase_getTitleInSingleQuotes() {
    // setup
    final var testUnit = Mockito.mock(OptionalTitleHolder.class);
    Mockito.when(testUnit.getTitleInSingleQuotes()).thenCallRealMethod();
    Mockito.when(testUnit.hasTitle()).thenReturn(true);
    Mockito.when(testUnit.getTitle()).thenReturn("title");

    // execute
    final var result = testUnit.getTitleInSingleQuotes();

    // verify
    assertThat(result).isEqualTo("'title'");
  }
}
