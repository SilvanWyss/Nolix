/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.main;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.label.Label;
import ch.nolix.system.control.verticalstack.VerticalStack;
import ch.nolix.system.webgui.main.LayerStack;
import ch.nolix.system.webgui.main.WebGui;

/**
 * @author Silvan Wyss
 */
final class LayerStackTest {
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

  @Test
  void testCase_getStoredControls_whenContains1Control() {
    // setup
    final var testUnit = LayerStack.forWebGui(new WebGui());
    final var label = new Label();
    testUnit.pushLayerWithRootControl(label);

    // execute
    final var result = testUnit.getStoredControls();

    // verify
    assertThat(result).containsExactlyInSameOrder(label);
  }

  @Test
  void testCase_getStoredControls_whenContains4Control() {
    // setup
    final var testUnit = LayerStack.forWebGui(new WebGui());
    final var verticalStack = new VerticalStack();
    final var label1 = new Label();
    final var label2 = new Label();
    final var label3 = new Label();
    verticalStack.addControls(label1, label2, label3);
    testUnit.pushLayerWithRootControl(verticalStack);

    // execute
    final var result = testUnit.getStoredControls();

    // verify
    assertThat(result).containsExactlyInSameOrder(verticalStack, label1, label2, label3);
  }

  @Test
  void testCase_getStoredControls_whenIsEmpty() {
    // setup
    final var testUnit = LayerStack.forWebGui(new WebGui());

    // setup verification
    assertThat(testUnit.isEmpty()).isTrue();

    // execute
    final var result = testUnit.getStoredControls();

    // verify
    assertThat(result).isEmpty();
  }
}
