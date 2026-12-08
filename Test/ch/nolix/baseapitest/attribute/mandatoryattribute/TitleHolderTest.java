/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.mandatoryattribute.TitleHolder;

/**
 * @author Silvan Wyss
 */
final class TitleHolderTest {
  @Test
  void testCase_getTitleInSingleQuotes() {
    // setup
    final var testUnit = Mockito.mock(TitleHolder.class);
    Mockito.when(testUnit.getTitleInSingleQuotes()).thenCallRealMethod();
    Mockito.when(testUnit.getTitle()).thenReturn("title");

    // execute
    final var result = testUnit.getTitleInSingleQuotes();

    // verify
    assertThat(result).isEqualTo("'title'");
  }
}
