/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapitest.style.model.iselectingstyle;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.systemapi.style.model.ISelectingStyle;

/**
 * @author Silvan Wyss
 */
final class SkipsChildElementsTest {
  @Test
  void testCase_skipsChildElements_whenDoesNotSelectChildElements() {
    // setup
    final ISelectingStyle<?> testUnit = Mockito.mock(ISelectingStyle.class);
    Mockito.when(testUnit.skipsChildElements()).thenCallRealMethod();
    Mockito.when(testUnit.selectsChildElements()).thenReturn(false);

    // execute
    final var result = testUnit.skipsChildElements();

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_skipsChildElements_whenSelectsChildElements() {
    // setup
    final ISelectingStyle<?> testUnit = Mockito.mock(ISelectingStyle.class);
    Mockito.when(testUnit.skipsChildElements()).thenCallRealMethod();
    Mockito.when(testUnit.selectsChildElements()).thenReturn(true);

    // execute
    final var result = testUnit.skipsChildElements();

    // verify
    assertThat(result).isFalse();
  }
}
