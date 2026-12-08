/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.main;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.graphic.color.X11ColorCatalog;
import ch.nolix.system.graphic.image.MutableImage;
import ch.nolix.system.webgui.main.Layer;
import ch.nolix.system.webgui.main.WebGui;

/**
 * @author Silvan Wyss
 */
final class WebGuiTest {
  @Test
  void testCase_constructor() {
    // execute
    final var result = new WebGui();

    // verify
    assertThat(result.getTitle()).isEqualTo(WebGui.DEFAULT_TITLE);
    assertThat(result.getIcon()).isEqualTo(WebGui.DEFAULT_ICON);
    assertThat(result.getBackgroundColor()).isEqualTo(WebGui.DEFAULT_BACKGROUND_COLOR);
    assertThat(result.isEmpty()).isTrue();
    assertThat(result.getTokens()).isEmpty();
  }

  @Test
  void testCase_reset() {
    // setup
    final var testUnit = new WebGui();
    testUnit.setTitle("my_title");
    testUnit.setIcon(MutableImage.withWidthAndHeightAndColor(100, 5, X11ColorCatalog.BLUE));
    testUnit.pushLayer(new Layer());
    testUnit.addToken("my_token");

    // execute
    testUnit.reset();

    // verify
    assertThat(testUnit.getTitle()).isEqualTo(WebGui.DEFAULT_TITLE);
    assertThat(testUnit.getIcon()).isEqualTo(WebGui.DEFAULT_ICON);
    assertThat(testUnit.isEmpty()).isTrue();
    assertThat(testUnit.getTokens()).isEmpty();
  }
}
