/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.generalstate.staterequest;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.generalstate.staterequest.AlivenessRequestable;

/**
 * @author Silvan Wyss
 */
final class AlivenessRequestableTest {
  @Test
  void testCase_isOutdated_whenIsAlive() {
    // setup
    final var testUnit = Mockito.mock(AlivenessRequestable.class);
    Mockito.when(testUnit.isOutdated()).thenCallRealMethod();
    Mockito.when(testUnit.isAlive()).thenReturn(true);

    // execute
    final var result = testUnit.isOutdated();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isOutdated_whenIsNotAlive() {
    // setup
    final var testUnit = Mockito.mock(AlivenessRequestable.class);
    Mockito.when(testUnit.isOutdated()).thenCallRealMethod();
    Mockito.when(testUnit.isAlive()).thenReturn(false);

    // execute
    final var result = testUnit.isOutdated();

    // verify
    assertThat(result).isTrue();
  }
}
