/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.optionalattribute;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.optionalattribute.OptionalIdHolder;

/**
 * @author Silvan Wyss
 */
final class OptionalIdHolderTest {
  @Test
  void testCase_getIdInSingleQuotes() {
    // setup
    final var testUnit = Mockito.mock(OptionalIdHolder.class);
    Mockito.when(testUnit.getIdInSingleQuotes()).thenCallRealMethod();
    Mockito.when(testUnit.hasId()).thenReturn(true);
    Mockito.when(testUnit.getId()).thenReturn("id");

    // execute
    final var result = testUnit.getIdInSingleQuotes();

    // verify
    assertThat(result).isEqualTo("'id'");
  }

  @Test
  void testCase_hasId_whenDoesNotHaveAId() {
    // setup
    final var testUnit = Mockito.mock(OptionalIdHolder.class);
    Mockito.when(testUnit.hasId(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.hasId()).thenReturn(false);

    // execute
    final var result = testUnit.hasId("id");

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasId_whenHasAnotherId() {
    // setup
    final var testUnit = Mockito.mock(OptionalIdHolder.class);
    Mockito.when(testUnit.hasId(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.hasId()).thenReturn(true);
    Mockito.when(testUnit.getId()).thenReturn("id");

    // execute
    final var result = testUnit.hasId("Id");

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasId_whenHasTheGivenId() {
    // setup
    final var testUnit = Mockito.mock(OptionalIdHolder.class);
    Mockito.when(testUnit.hasId(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.hasId()).thenReturn(true);
    Mockito.when(testUnit.getId()).thenReturn("id");

    // execute
    final var result = testUnit.hasId("id");

    // verify
    assertThat(result).isTrue();
  }
}
