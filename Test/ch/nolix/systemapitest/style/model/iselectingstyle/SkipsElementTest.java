/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapitest.style.model.iselectingstyle;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.systemapi.style.model.ISelectingStyle;
import ch.nolix.systemapi.style.stylable.StylableElement;

/**
 * @author Silvan Wyss
 */
final class SkipsElementTest {
  @Test
  void testCase_skipsElement_whenDoesNotSelectTheGivenElement() {
    // setup
    final var element = Mockito.mock(StylableElement.class);
    final ISelectingStyle<?> testUnit = Mockito.mock(ISelectingStyle.class);
    Mockito.when(testUnit.skipsElement(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.selectsElement(element)).thenReturn(false);

    // execute
    final var result = testUnit.skipsElement(element);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_skipsElement_whenSelectsTheGivenElement() {
    // setup
    final var element = Mockito.mock(StylableElement.class);
    final ISelectingStyle<?> testUnit = Mockito.mock(ISelectingStyle.class);
    Mockito.when(testUnit.skipsElement(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.selectsElement(element)).thenReturn(true);

    // execute
    final var result = testUnit.skipsElement(element);

    // verify
    assertThat(result).isFalse();
  }
}
