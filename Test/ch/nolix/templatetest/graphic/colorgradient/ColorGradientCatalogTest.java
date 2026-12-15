/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.templatetest.graphic.colorgradient;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.systemapi.graphic.graphicproperty.Direction;
import ch.nolix.template.graphic.colorgradient.ColorGradientCatalog;

/**
 * @author Silvan Wyss
 */
final class ColorGradientCatalogTest {
  @Test
  void testCase_verticalBlackWhiteColorGradient() {
    // verify
    assertThat(ColorGradientCatalog.VERTICAL_BLACK_WHITE_COLOR_GRADIENT.getDirection()).is(Direction.VERTICAL);
    assertThat(ColorGradientCatalog.VERTICAL_BLACK_WHITE_COLOR_GRADIENT.getColor1())
      .hasStringRepresentation("Color(0x000000)");
    assertThat(ColorGradientCatalog.VERTICAL_BLACK_WHITE_COLOR_GRADIENT.getColor2())
      .hasStringRepresentation("Color(0xFFFFFF)");
  }

  @Test
  void testCase_verticalGreyWhiteColorGradient() {
    // verify
    assertThat(ColorGradientCatalog.VERTICAL_GREY_WHITE_COLOR_GRADIENT.getDirection()).is(Direction.VERTICAL);
    assertThat(ColorGradientCatalog.VERTICAL_GREY_WHITE_COLOR_GRADIENT.getColor1())
      .hasStringRepresentation("Color(0x808080)");
    assertThat(ColorGradientCatalog.VERTICAL_GREY_WHITE_COLOR_GRADIENT.getColor2())
      .hasStringRepresentation("Color(0xFFFFFF)");
  }

  @Test
  void testCase_verticalRedWhiteColorGradient() {
    // verify
    assertThat(ColorGradientCatalog.VERTICAL_RED_WHITE_COLOR_GRADIENT.getDirection()).is(Direction.VERTICAL);
    assertThat(ColorGradientCatalog.VERTICAL_RED_WHITE_COLOR_GRADIENT.getColor1())
      .hasStringRepresentation("Color(0xFF0000)");
    assertThat(ColorGradientCatalog.VERTICAL_RED_WHITE_COLOR_GRADIENT.getColor2())
      .hasStringRepresentation("Color(0xFFFFFF)");
  }
}
