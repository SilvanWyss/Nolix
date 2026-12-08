/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.graphic.color.colorgradient;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.graphic.color.ColorGradient;
import ch.nolix.system.graphic.color.X11ColorCatalog;
import ch.nolix.systemapi.graphic.graphicproperty.Direction;

/**
 * @author Silvan Wyss
 */
final class ColorGradientTest {
  @Test
  void testCase_getSpecification() {
    // setup
    final var testUnit = ColorGradient.withDirectionAndColors(Direction.HORIZONTAL, X11ColorCatalog.BLACK,
      X11ColorCatalog.WHITE);

    // execute
    final var result = testUnit.getSpecification();

    // verify
    assertThat(result).hasStringRepresentation("ColorGradient(HORIZONTAL,0x000000,0xFFFFFF)");
  }

  @Test
  void testCase_withColors() {
    // execute
    final var result = ColorGradient.withColors(X11ColorCatalog.BLACK, X11ColorCatalog.WHITE);

    // verify
    assertThat(result.getDirection()).is(Direction.VERTICAL);
    assertThat(result.getColor1()).is(X11ColorCatalog.BLACK);
    assertThat(result.getColor2()).is(X11ColorCatalog.WHITE);
  }

  @Test
  void testCase_withDirectionAndColors() {
    // execute
    final var result = ColorGradient.withDirectionAndColors(Direction.HORIZONTAL, X11ColorCatalog.BLACK,
      X11ColorCatalog.WHITE);

    // verify
    assertThat(result.getDirection()).is(Direction.HORIZONTAL);
    assertThat(result.getColor1()).is(X11ColorCatalog.BLACK);
    assertThat(result.getColor2()).is(X11ColorCatalog.WHITE);
  }
}
