/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.resourcecontrol.resourcerequest;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.resourcecontrol.resourcerequest.OpennessRequestable;

/**
 * @author Silvan Wyss
 */
final class OpennessRequestableTest {
  @Test
  void testCase_isOpen_whenIsClosed() {
    // setup
    final var testUnit = Mockito.mock(OpennessRequestable.class);
    Mockito.when(testUnit.isOpen()).thenCallRealMethod();
    Mockito.when(testUnit.isClosed()).thenReturn(true);

    // execute
    final var result = testUnit.isOpen();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isOpen_whenIsNotClosed() {
    // setup
    final var testUnit = Mockito.mock(OpennessRequestable.class);
    Mockito.when(testUnit.isOpen()).thenCallRealMethod();
    Mockito.when(testUnit.isClosed()).thenReturn(false);

    // execute
    final var result = testUnit.isOpen();

    // verify
    assertThat(result).isTrue();
  }
}
