/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.optionalattribute.optionalnameholder;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.optionalattribute.OptionalNameHolder;

/**
 * @author Silvan Wyss
 */
final class OptionalNameHolderTest {
  @Test
  void testCase_getNameInSingleQuotes() {
    // setup
    final var testUnit = Mockito.mock(OptionalNameHolder.class);
    Mockito.when(testUnit.getNameInSingleQuotes()).thenCallRealMethod();
    Mockito.when(testUnit.hasName()).thenReturn(true);
    Mockito.when(testUnit.getName()).thenReturn("name");

    // execute
    final var result = testUnit.getNameInSingleQuotes();

    // verify
    assertThat(result).isEqualTo("'name'");
  }
}
