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
final class HasSameNameAsTest {
  @Test
  void testCase_hasSameNameAs_whenDoesNotHaveTheSameName() {
    // setup step 1: create nameHolderMock
    final var nameHolderMock = Mockito.mock(NameHolder.class);
    Mockito.when(nameHolderMock.getName()).thenReturn("Name");

    // setup step 2: create testUnit
    final var testUnit = Mockito.mock(NameHolder.class);
    Mockito.when(testUnit.hasSameNameAs(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getName()).thenReturn("name");

    // execute
    final var result = testUnit.hasSameNameAs(nameHolderMock);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasSameNameAs_whenHasTheSameName() {
    // setup step 1: create nameHolderMock
    final var nameHolderMock = Mockito.mock(NameHolder.class);
    Mockito.when(nameHolderMock.getName()).thenReturn("name");

    // setup step 2: create testUnit
    final var testUnit = Mockito.mock(NameHolder.class);
    Mockito.when(testUnit.hasSameNameAs(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getName()).thenReturn("name");

    // execute
    final var result = testUnit.hasSameNameAs(nameHolderMock);

    // verify
    assertThat(result).isTrue();
  }
}
