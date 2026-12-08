/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.environment.nolixlicense;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.environment.nolixlicense.NolixPremium2027;

/**
 * @author Silvan Wyss
 */
final class NolixPremium2027Test {
  @Test
  void testCase_activateWithKey_whenGivenKeyIsWrong() {
    // setup
    final var testUnit = new NolixPremium2027();

    // verify setup
    assertThat(testUnit.isActivated()).isFalse();

    // execute & verify
    assertThatRunning(() -> testUnit.activateWithKey("123456")).throwsException();
    assertThat(testUnit.isActivated()).isFalse();
  }
}
