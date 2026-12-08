/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.main.layerstack;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.label.Label;
import ch.nolix.system.webgui.main.LayerStack;
import ch.nolix.system.webgui.main.WebGui;

/**
 * @author Silvan Wyss
 */
final class GetOptionalStoredControlByInternalIdTest {
  @Test
  void testCase_getOptionalStoredControlByInternalId_whenContainsSuchAControl() {
    // setup
    final var control = new Label();
    final var testUnit = LayerStack.forWebGui(new WebGui());
    testUnit.pushLayerWithRootControl(control);

    // execute
    final var result = testUnit.getOptionalStoredControlByInternalId(control.getInternalId());

    // verify
    assertThat(result.get()).is(control); // NOSONAR: The current test case expects a non-empty result.
  }

  @Test
  void testCase_getOptionalStoredControlByInternalId_whenIsEmpty() {
    // setup
    final var control = new Label();
    final var testUnit = LayerStack.forWebGui(new WebGui());

    // setup verification
    assertThat(testUnit.isEmpty()).isTrue();

    // execute
    final var result = testUnit.getOptionalStoredControlByInternalId(control.getInternalId());

    // verify
    assertThat(result.isEmpty()).isTrue();
  }
}
