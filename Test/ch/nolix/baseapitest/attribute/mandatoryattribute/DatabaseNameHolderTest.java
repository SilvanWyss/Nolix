/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.mandatoryattribute.DatabaseNameHolder;

/**
 * @author Silvan Wyss
 */
final class DatabaseNameHolderTest {
  @Test
  void testCase_getDatabaseNameInSingleQuotes() {
    // setup
    final var testUnit = Mockito.mock(DatabaseNameHolder.class);
    Mockito.when(testUnit.getDatabaseNameInSingleQuotes()).thenCallRealMethod();
    Mockito.when(testUnit.getDatabaseName()).thenReturn("database");

    // execute
    final var result = testUnit.getDatabaseNameInSingleQuotes();

    // verify
    assertThat(result).isEqualTo("'database'");
  }
}
