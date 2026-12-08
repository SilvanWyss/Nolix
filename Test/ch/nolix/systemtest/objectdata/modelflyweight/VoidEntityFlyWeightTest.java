/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.modelflyweight;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.objectdata.modelflyweight.VoidEntityFlyWeight;

/**
 * @author Silvan Wyss
 */
final class VoidEntityFlyWeightTest {
  @Test
  void testCase_creation() {
    // execute
    final var testUnit = new VoidEntityFlyWeight();

    // verify
    assertThat(testUnit.isVoid()).isTrue();
  }
}
