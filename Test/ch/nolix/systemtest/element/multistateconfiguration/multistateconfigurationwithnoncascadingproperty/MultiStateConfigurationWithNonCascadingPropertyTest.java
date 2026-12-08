/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.element.multistateconfiguration.multistateconfigurationwithnoncascadingproperty;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.element.multistateconfiguration.AbstractMultiStateConfiguration;
import ch.nolix.system.element.multistateconfiguration.NonCascadingProperty;
import ch.nolix.system.graphic.color.Color;
import ch.nolix.system.graphic.color.X11ColorCatalog;

/**
 * @author Silvan Wyss
 */
final class MultiStateConfigurationWithNonCascadingPropertyTest {
  private enum CustomState {
    A,
    B,
    C,
    D
  }

  private static final class CustomFormatElement
  extends AbstractMultiStateConfiguration<CustomFormatElement, CustomState> {
    final NonCascadingProperty<CustomState, Color> color = //
    NonCascadingProperty.withNameAndStateClassAndValueMapperAndSpecificationMapperAndDefaultValue(
      "Color",
      CustomState.class,
      Color::fromSpecification,
      Color::getSpecification,
      X11ColorCatalog.WHITE);

    CustomFormatElement() {
      super(CustomState.A);

      reset();
    }
  }

  @Test
  void testCase_constructor() {
    // execute
    final var testUnit = new CustomFormatElement();

    // verify
    assertThat(testUnit.color.getName()).isEqualTo("Color");
  }

  @Test
  void testCase_getSpecification() {
    // setup
    final var testUnit = new CustomFormatElement();
    testUnit.color.setValueForState(CustomState.A, X11ColorCatalog.BLACK);
    testUnit.color.setValueForState(CustomState.B, X11ColorCatalog.BLUE);
    testUnit.color.setValueForState(CustomState.C, X11ColorCatalog.RED);
    testUnit.color.setValueForState(CustomState.D, X11ColorCatalog.GREEN);

    // execute
    final var result = testUnit.getSpecification();

    // verify
    assertThat(result).hasStringRepresentation(
      "CustomFormatElement(AColor(0x000000),BColor(0x0000FF),CColor(0xFF0000),DColor(0x008000))");
  }
}
