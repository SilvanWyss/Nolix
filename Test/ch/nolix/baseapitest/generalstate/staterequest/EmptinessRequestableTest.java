/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.generalstate.staterequest;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.generalstate.staterequest.EmptinessRequestable;

/**
 * @author Silvan Wyss
 */
final class EmptinessRequestableTest {
  @Test
  void testCase_containsAny_whenIsEmpty() {
    // setup
    final var testUnit = Mockito.mock(EmptinessRequestable.class);
    Mockito.when(testUnit.containsAny()).thenCallRealMethod();
    Mockito.when(testUnit.isEmpty()).thenReturn(true);

    // execute
    final var result = testUnit.containsAny();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_containsAny_whenIsNotEmpty() {
    // setup
    final var testUnit = Mockito.mock(EmptinessRequestable.class);
    Mockito.when(testUnit.containsAny()).thenCallRealMethod();
    Mockito.when(testUnit.isEmpty()).thenReturn(false);

    // execute
    final var result = testUnit.containsAny();

    // verify
    assertThat(result).isTrue();
  }
}
