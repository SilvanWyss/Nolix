/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.main.layer;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.label.Label;
import ch.nolix.system.webgui.main.Layer;

/**
 * @author Silvan Wyss
 */
final class ClearTest {
  @Test
  void testCase_clear_whenContainsAny() {
    // setup
    final var testUnit = new Layer();
    testUnit.setRootControl(new Label());

    // setup verification
    assertThat(testUnit.containsAny()).isTrue();

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit.isEmpty()).isTrue();
  }

  @Test
  void testCase_clear_whenIsEmpty() {
    // setup
    final var testUnit = new Layer();

    // setup verification
    assertThat(testUnit.isEmpty()).isTrue();

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit.isEmpty()).isTrue();
  }
}
