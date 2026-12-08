/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.resourcecontrol.closecontroller.groupcloseable;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.resourcecontrol.closecontroller.GroupCloseable;
import ch.nolix.baseapi.resourcecontrol.closecontroller.ICloseController;

/**
 * @author Silvan Wyss
 */
final class IsClosedTest {
  @Test
  void testCase_isClosed_whenCloseControllerHasClosed() {
    // setup
    final var closeControllerMock = Mockito.mock(ICloseController.class);
    Mockito.when(closeControllerMock.hasClosed()).thenReturn(true);
    final var testUnit = Mockito.mock(GroupCloseable.class);
    Mockito.when(testUnit.isClosed()).thenCallRealMethod();
    Mockito.when(testUnit.getStoredCloseController()).thenReturn(closeControllerMock);

    // execute
    final var result = testUnit.isClosed();

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_isClosed_whenCloseControllerHasNotClosed() {
    // setup
    final var closeControllerMock = Mockito.mock(ICloseController.class);
    Mockito.when(closeControllerMock.hasClosed()).thenReturn(false);
    final var testUnit = Mockito.mock(GroupCloseable.class);
    Mockito.when(testUnit.isClosed()).thenCallRealMethod();
    Mockito.when(testUnit.getStoredCloseController()).thenReturn(closeControllerMock);

    // execute
    final var result = testUnit.isClosed();

    // verify
    assertThat(result).isFalse();
  }
}
