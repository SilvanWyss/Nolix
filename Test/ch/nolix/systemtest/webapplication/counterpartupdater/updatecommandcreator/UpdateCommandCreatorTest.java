/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webapplication.counterpartupdater.updatecommandcreator;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.webapplication.counterpartupdater.UpdateCommandCreator;
import ch.nolix.system.webgui.main.WebGui;

/**
 * @author Silvan Wyss
 */
final class UpdateCommandCreatorTest {
  @Test
  void testCase_createSetCssCommandForWebGui() {
    // setup
    final var webGui = new WebGui();
    final var testUnit = new UpdateCommandCreator();

    // execute
    final var result = testUnit.createSetCssCommandForWebGui(webGui);

    // verify
    assertThat(result.toString()).matches("GUI.SetCSS(.*)");
  }

  @Test
  void testCase_createSetTitleCommandForTitle() {
    // setup
    final var testUnit = new UpdateCommandCreator();

    // execute
    final var result = testUnit.createSetTitleCommandForTitle("my_title");

    // verify
    assertThat(result).hasStringRepresentation("GUI.SetTitle(my_title)");
  }

  @Test
  void testCase_createSetTitleCommandForWebGui() {
    // setup
    final var webGui = new WebGui().setTitle("my_title");
    final var testUnit = new UpdateCommandCreator();

    // execute
    final var result = testUnit.createSetTitleCommandForWebGui(webGui);

    // verify
    assertThat(result).hasStringRepresentation("GUI.SetTitle(my_title)");
  }
}
