/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.style.model.style;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.system.graphic.color.X11ColorCatalog;
import ch.nolix.system.style.model.Style;
import ch.nolix.system.webgui.main.WebGui;

/**
 * @author Silvan Wyss
 */
final class StyleTest {
  @Test
  void testCase_applyToElement() {
    // setup step 1: create WebGui
    final var webGui = new WebGui();

    // setup step 2: create testUnit
    final var testUnit = //
    Style.withAttachingAttributesAndSubStyles(
      ImmutableList.withElements("Title(my_title)", "Background(Color(Blue))"),
      ImmutableList.createEmpty());

    // execute
    testUnit.applyToElement(webGui);

    // verify
    assertThat(webGui.getTitle()).isEqualTo("my_title");
    assertThat(webGui.getBackgroundColor()).isEqualTo(X11ColorCatalog.BLUE);
  }
}
