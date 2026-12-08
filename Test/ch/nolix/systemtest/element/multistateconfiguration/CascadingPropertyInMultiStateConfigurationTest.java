/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.element.multistateconfiguration;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.element.multistateconfiguration.AbstractMultiStateConfiguration;
import ch.nolix.system.element.multistateconfiguration.CascadingProperty;
import ch.nolix.system.graphic.color.Color;
import ch.nolix.system.graphic.color.X11ColorCatalog;

/**
 * @author Silvan Wyss
 */
final class CascadingPropertyInMultiStateConfigurationTest {
  private enum CustomState {
    A,
    B,
    C,
    D
  }

  private static final class CustomMultiStateConfiguration
  extends AbstractMultiStateConfiguration<CustomMultiStateConfiguration, CustomState> {
    static final CustomState BASE_STATE = CustomState.A;

    final CascadingProperty<CustomState, Color> testUnit = //
    CascadingProperty.withNameAndStateClassAndValueMapperAndSpecificationMapperAndDefaultValue(
      "Color",
      CustomState.class,
      Color::fromSpecification,
      Color::getSpecification,
      X11ColorCatalog.WHITE);

    CustomMultiStateConfiguration() {
      super(BASE_STATE);

      reset();
    }
  }

  @Test
  void testCase_getValueWhenHasState_whenDefinesValueForGivenState() {
    // setup
    final var multiStateConfiguration = new CustomMultiStateConfiguration();
    multiStateConfiguration.testUnit.setValueForState(CustomState.C, X11ColorCatalog.RED);

    // execute
    final var result = multiStateConfiguration.testUnit.getValueWhenHasState(CustomState.C);

    // verify
    assertThat(result).is(X11ColorCatalog.RED);
  }

  @Test
  void testCase_getValueWhenHasState_whenDoesNotDefineValueForGivenState() {
    // setup
    final var multiStateConfiguration = new CustomMultiStateConfiguration();
    multiStateConfiguration.testUnit.setUndefinedForState(CustomState.C);

    // execute
    final var result = multiStateConfiguration.testUnit.getValueWhenHasState(CustomState.C);

    // verify
    assertThat(result).is(X11ColorCatalog.WHITE);
  }

  @Test
  void testCase_getValueWhenHasState_whenDoesNotDefineValueForGivenStateAndDefinesValueForBaseState() {
    // setup
    final var multiStateConfiguration = new CustomMultiStateConfiguration();
    multiStateConfiguration.testUnit.setValueForState(CustomState.A, X11ColorCatalog.RED);
    multiStateConfiguration.testUnit.setUndefinedForState(CustomState.C);

    // execute
    final var result = multiStateConfiguration.testUnit.getValueWhenHasState(CustomState.C);

    // verify
    assertThat(result).is(X11ColorCatalog.RED);
  }

  @Test
  void testCase_getValueWhenHasState_whenDoesNotDefineValueForGivenStateAndGetsValueFromParent() {
    // setup
    final var parentMultiStateConfiguration = new CustomMultiStateConfiguration();
    parentMultiStateConfiguration.testUnit.setValueForState(CustomState.C, X11ColorCatalog.RED);
    final var multiStateConfiguration = new CustomMultiStateConfiguration();
    parentMultiStateConfiguration.addChild(multiStateConfiguration);
    multiStateConfiguration.testUnit.setUndefinedForState(CustomState.C);

    // execute
    final var result = multiStateConfiguration.testUnit.getValueWhenHasState(CustomState.C);

    // verify
    assertThat(result).is(X11ColorCatalog.RED);
  }
}
