/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.controltool;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.button.Button;
import ch.nolix.system.control.floatcontainer.FloatContainer;
import ch.nolix.system.control.imagecontrol.ImageControl;
import ch.nolix.system.control.label.Label;
import ch.nolix.system.control.link.Link;
import ch.nolix.system.control.textbox.Textbox;
import ch.nolix.system.control.verticalstack.VerticalStack;
import ch.nolix.system.webgui.controltool.ControlAnalyzer;

/**
 * @author Silvan Wyss
 */
final class ControlAnalyzerTest {
  @Test
  void testCase_firstControlContainsSecondControl_whenGivenFirstControlContainsTheGivenSecondControlDirectly() {
    // setup
    final var label = new Label();
    final var verticalStack = new VerticalStack().addControls(new Button(), new Link(), label);
    final var testUnit = new ControlAnalyzer();

    // execute
    final var result = testUnit.firstControlContainsSecondControl(verticalStack, label);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_firstControlContainsSecondControl_whenGivenFirstControlContainsTheGivenSecondControlRecursively() {
    // setup
    final var label = new Label();
    final var verticalStack = //
    new VerticalStack()
      .addControls(
        new Button(),
        new Link(),
        new FloatContainer()
          .addControls(
            new Textbox(),
            new ImageControl(),
            label));
    final var testUnit = new ControlAnalyzer();

    // execute
    final var result = testUnit.firstControlContainsSecondControl(verticalStack, label);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_firstControlContainsSecondControl_whenGivenFirstControlIsNull() {
    // setup
    final var testUnit = new ControlAnalyzer();

    // execute
    final var result = testUnit.firstControlContainsSecondControl(null, new Label());

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_firstControlContainsSecondControl_whenGivenSecondControlIsNull() {
    // setup
    final var testUnit = new ControlAnalyzer();

    // execute
    final var result = testUnit.firstControlContainsSecondControl(new Label(), null);

    // verify
    assertThat(result).isFalse();
  }
}
