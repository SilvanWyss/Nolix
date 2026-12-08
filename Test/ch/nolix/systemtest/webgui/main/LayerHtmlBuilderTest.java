/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.main;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.webgui.main.Layer;
import ch.nolix.system.webgui.main.LayerHtmlBuilder;

/**
 * @author Silvan Wyss
 */
final class LayerHtmlBuilderTest {
  @Test
  void testCase_createIdHtmlAttributeForLayer() {
    // setup
    final var layer = new Layer();

    // execute
    final var result = LayerHtmlBuilder.createIdHtmlAttributeForLayer(layer);

    // verify
    assertThat(result.hasName("id")).isTrue();
    assertThat(result.getValue().startsWith("i")).isTrue();
  }
}
