/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute.idholder;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.mandatoryattribute.IdHolder;

/**
 * @author Silvan Wyss
 */
final class IdHolderTest {
  @Test
  void testCase_getIdInSingleQuotes() {
    // setup
    final var testUnit = Mockito.mock(IdHolder.class);
    Mockito.when(testUnit.getIdInSingleQuotes()).thenCallRealMethod();
    Mockito.when(testUnit.getId()).thenReturn("id");

    // execute
    final var result = testUnit.getIdInSingleQuotes();

    // verify
    assertThat(result).isEqualTo("'id'");
  }
}
