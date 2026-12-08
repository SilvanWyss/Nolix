/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.element.multistateconfiguration.multistateconfigurationwithnoncascadingproperty;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.system.element.multistateconfiguration.AbstractMultiStateConfiguration;
import ch.nolix.system.element.multistateconfiguration.NonCascadingProperty;
import ch.nolix.system.graphic.color.Color;
import ch.nolix.system.graphic.color.X11ColorCatalog;

/**
 * @author Silvan Wyss
 */
final class AddOrChangeAttributeTest {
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
  void testCase_addOrChangeAttribute_1A() {
    // setup
    final var testUnit = new CustomFormatElement();

    // execute
    testUnit.addOrChangeAttribute(ImmutableNode.fromString("AColor(0xFF0000)"));

    // verify
    assertThat(testUnit.color.getValueOfState(CustomState.A)).isEqualTo(X11ColorCatalog.RED);
  }

  @Test
  void testCase_addOrChangeAttribute_1B() {
    // setup
    final var testUnit = new CustomFormatElement();

    // execute
    testUnit.addOrChangeAttribute(ImmutableNode.fromString("BColor(0xFF0000)"));

    // verify
    assertThat(testUnit.color.getValueOfState(CustomState.B)).isEqualTo(X11ColorCatalog.RED);
  }

  @Test
  void testCase_addOrChangeAttribute_1C() {
    // setup
    final var testUnit = new CustomFormatElement();

    // execute
    testUnit.addOrChangeAttribute(ImmutableNode.fromString("CColor(0xFF0000)"));

    // verify
    assertThat(testUnit.color.getValueOfState(CustomState.C)).isEqualTo(X11ColorCatalog.RED);
  }

  @Test
  void testCase_addOrChangeAttribute_1D() {
    // setup
    final var testUnit = new CustomFormatElement();

    // execute
    testUnit.addOrChangeAttribute(ImmutableNode.fromString("DColor(0xFF0000)"));

    // verify
    assertThat(testUnit.color.getValueOfState(CustomState.D)).isEqualTo(X11ColorCatalog.RED);
  }
}
