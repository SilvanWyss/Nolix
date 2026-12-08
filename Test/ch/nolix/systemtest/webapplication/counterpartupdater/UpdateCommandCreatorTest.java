/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webapplication.counterpartupdater;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.button.Button;
import ch.nolix.system.control.textbox.Textbox;
import ch.nolix.system.webapplication.counterpartupdater.UpdateCommandCreator;
import ch.nolix.system.webgui.main.WebGui;

/**
 * @author Silvan Wyss
 */
final class UpdateCommandCreatorTest {
  @Test
  void testCase_createSetCssCommandFromWebGui() {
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
  void testCase_createSetTitleCommandFromWebGui() {
    // setup
    final var webGui = new WebGui().setTitle("my_title");
    final var testUnit = new UpdateCommandCreator();

    // execute
    final var result = testUnit.createSetTitleCommandForWebGui(webGui);

    // verify
    assertThat(result).hasStringRepresentation("GUI.SetTitle(my_title)");
  }

  @Test
  void testCase_createSetUserInputFunctionsCommandFromWebGui_whenGivenWebGuiContainsAButton() {
    // setup
    final var button = new Button();
    final var webGui = new WebGui().pushLayerWithRootControl(button);
    final var testUnit = new UpdateCommandCreator();

    // execute
    final var result = testUnit.createSetUserInputFunctionsCommandForWebGui(webGui);

    // verify
    assertThat(result).hasStringRepresentation("GUI.SetUserInputFunctions");
  }

  @Test
  void testCase_createSetUserInputFunctionsCommandFromWebGui_whenGivenWebGuiContainsATextbox() {
    // setup
    final var textbox = new Textbox();
    final var webGui = new WebGui().pushLayerWithRootControl(textbox);
    final var testUnit = new UpdateCommandCreator();

    // execute
    final var result = testUnit.createSetUserInputFunctionsCommandForWebGui(webGui);

    // verify
    assertThat(result).hasStringRepresentation(
      "GUI.SetUserInputFunctions((" + textbox.getInternalId() + ",return x$Dvalue;))");
  }

  @Test
  void testCase_createSetUserInputFunctionsCommandFromWebGui_whenGivenWebGuiIsEmpty() {
    // setup
    final var webGui = new WebGui();
    final var testUnit = new UpdateCommandCreator();

    // execute
    final var result = testUnit.createSetUserInputFunctionsCommandForWebGui(webGui);

    // verify
    assertThat(result).hasStringRepresentation("GUI.SetUserInputFunctions");
  }
}
