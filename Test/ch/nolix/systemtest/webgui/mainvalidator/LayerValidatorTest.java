/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.mainvalidator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentBelongsToParentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotBelongToParentException;
import ch.nolix.system.webgui.main.Layer;
import ch.nolix.system.webgui.main.WebGui;
import ch.nolix.system.webgui.mainvalidator.LayerValidator;

/**
 * @author Silvan Wyss
 */
final class LayerValidatorTest {
  @Test
  void testCase_assertBelongsToGui_whenGivenLayerBelongsToAGui() {
    // setup
    final var layer = new Layer();
    new WebGui().pushLayer(layer);
    final var testUnit = new LayerValidator();

    // setup verification
    assertThat(layer.belongsToGui()).isTrue();

    // execute & verify
    assertThatRunning(() -> testUnit.assertBelongsToGui(layer)).doesNotThrowException();
  }

  @Test
  void testCase_assertBelongsToGui_whenGivenLayerDoesNotBelongToAGui() {
    // setup
    final var layer = new Layer();
    final var testUnit = new LayerValidator();

    // setup verification
    assertThat(layer.belongsToGui()).isFalse();

    // execute & verify
    assertThatRunning(() -> testUnit.assertBelongsToGui(layer))
      .throwsException()
      .ofType(ArgumentDoesNotBelongToParentException.class);
  }

  @Test
  void testCase_assertDoesNotBelongToGui_whenGivenLayerBelongsToAGui() {
    // setup
    final var layer = new Layer();
    new WebGui().pushLayer(layer);
    final var testUnit = new LayerValidator();

    // setup verification
    assertThat(layer.belongsToGui()).isTrue();

    // execute & verify
    assertThatRunning(() -> testUnit.assertDoesNotBelongToGui(layer))
      .throwsException()
      .ofType(ArgumentBelongsToParentException.class);
  }

  @Test
  void testCase_assertDoesNotBelongToGui_whenGivenLayerDoesNotBelongToAGui() {
    // setup
    final var layer = new Layer();
    final var testUnit = new LayerValidator();

    // setup verification
    assertThat(layer.belongsToGui()).isFalse();

    // execute & verify
    assertThatRunning(() -> testUnit.assertDoesNotBelongToGui(layer)).doesNotThrowException();
  }
}
