/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.main.layer;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.webgui.main.Layer;
import ch.nolix.system.webgui.main.WebGui;

/**
 * @author Silvan Wyss
 */
final class RemoveSelfFromGuiTest {
  @Test
  void testCase_removeSelfFromGui_whenBelongsToGui() {
    // setup
    final var webGui = new WebGui();
    final var testUnit = new Layer();
    webGui.pushLayer(testUnit);

    // setup verification
    assertThat(webGui.getStoredLayers()).contains(testUnit);
    assertThat(testUnit.belongsToGui()).isTrue();

    // execute
    testUnit.removeSelfFromGui();

    // verify
    assertThat(webGui.getStoredLayers().contains(testUnit)).isFalse();
    assertThat(testUnit.belongsToGui()).isFalse();
  }

  @Test
  void testCase_removeSelfFromGui_whenDoesNotBelongToGui() {
    // setup
    final var testUnit = new Layer();

    // setup verification
    assertThat(testUnit.belongsToGui()).isFalse();

    // execute
    assertThatRunning(testUnit::removeSelfFromGui).doesNotThrowException();
  }
}
