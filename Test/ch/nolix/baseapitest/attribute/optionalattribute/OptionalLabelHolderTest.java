/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.optionalattribute;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.optionalattribute.OptionalLabelHolder;

/**
 * @author Silvan Wyss
 */
final class OptionalLabelHolderTest {
  @Test
  void testCase_getLabelInSingleQuotes() {
    // setup
    final var testUnit = Mockito.mock(OptionalLabelHolder.class);
    Mockito.when(testUnit.getLabelInSingleQuotes()).thenCallRealMethod();
    Mockito.when(testUnit.hasLabel()).thenReturn(true);
    Mockito.when(testUnit.getLabel()).thenReturn("label");

    // execute
    final var result = testUnit.getLabelInSingleQuotes();

    // verify
    assertThat(result).isEqualTo("'label'");
  }
}
