/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute.idholder;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.mandatoryattribute.IdHolder;

/**
 * @author Silvan Wyss
 */
final class HasIdTest {
  @Test
  void testCase_hasId_whenDoesNotHaveTheGivenId() {
    // setup
    final var testUnit = Mockito.mock(IdHolder.class);
    Mockito.when(testUnit.hasId(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getId()).thenReturn("id");

    // execute
    final var result = testUnit.hasId("Id");

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasId_whenHasTheGivenId() {
    // setup
    final var testUnit = Mockito.mock(IdHolder.class);
    Mockito.when(testUnit.hasId(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getId()).thenReturn("id");

    // execute
    final var result = testUnit.hasId("id");

    // verify
    assertThat(result).isTrue();
  }
}
