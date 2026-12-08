/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute.nameholder;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.mandatoryattribute.NameHolder;

/**
 * @author Silvan Wyss
 */
final class HasNameTest {
  @Test
  void testCase_hasName_whenDoesNotHaveTheGivenName() {
    // setup
    final var testUnit = Mockito.mock(NameHolder.class);
    Mockito.when(testUnit.hasName(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getName()).thenReturn("name");

    // execute
    final var result = testUnit.hasName("Name");

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasName_whenHasTheGivenName() {
    // setup
    final var testUnit = Mockito.mock(NameHolder.class);
    Mockito.when(testUnit.hasName(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getName()).thenReturn("name");

    // execute
    final var result = testUnit.hasName("name");

    // verify
    assertThat(result).isTrue();
  }
}
