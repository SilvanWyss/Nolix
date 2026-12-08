/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.main;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.label.Label;
import ch.nolix.system.graphic.color.X11ColorCatalog;
import ch.nolix.system.webgui.main.Layer;
import ch.nolix.system.webgui.main.WebGui;
import ch.nolix.systemapi.gui.guiproperty.ContentAlignment;
import ch.nolix.systemapi.webgui.main.LayerRole;

/**
 * @author Silvan Wyss
 */
final class LayerTest {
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

  @Test
  void testCase_reset() {
    // setup
    final var testUnit = new Layer()
      .setId("id")
      .setRole(LayerRole.MAIN_LAYER)
      .setOpacity(0.5)
      .setBackgroundColor(X11ColorCatalog.AQUA)
      .setContentAlignment(ContentAlignment.BOTTOM_RIGHT)
      .setRootControl(new Label());

    // execute
    testUnit.reset();

    // verify
    assertThat(testUnit.hasId()).isFalse();
    assertThat(testUnit.hasRole()).isFalse();
    assertThat(testUnit.getOpacity()).isEqualTo(1.0);
    assertThat(testUnit.hasBackground()).isFalse();
    assertThat(testUnit.getContentAlignment()).is(ContentAlignment.TOP);
    assertThat(testUnit.isEmpty()).isTrue();
  }
}
