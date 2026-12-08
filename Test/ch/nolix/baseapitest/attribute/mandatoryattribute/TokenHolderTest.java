/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.attribute.mandatoryattribute;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import ch.nolix.baseapi.attribute.mandatoryattribute.TokenHolder;

/**
 * @author Silvan Wyss
 */
final class TokenHolderTest {
  @Test
  void testCase_hasToken_whenDoesNotHaveTheGivenToken() {
    // setup
    final var testUnit = Mockito.mock(TokenHolder.class);
    Mockito.when(testUnit.hasToken(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getToken()).thenReturn("token");

    // execute
    final var result = testUnit.hasToken("Token");

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_hasToken_whenHasTheGivenToken() {
    // setup
    final var testUnit = Mockito.mock(TokenHolder.class);
    Mockito.when(testUnit.hasToken(ArgumentMatchers.any())).thenCallRealMethod();
    Mockito.when(testUnit.getToken()).thenReturn("token");

    // execute
    final var result = testUnit.hasToken("token");

    // verify
    assertThat(result).isTrue();
  }
}
