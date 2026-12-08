/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.control.verticalstack;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.system.control.label.Label;
import ch.nolix.system.control.verticalstack.VerticalStack;
import ch.nolix.system.control.verticalstack.VerticalStackHtmlBuilder;
import ch.nolix.systemapi.control.verticalstack.IVerticalStack;
import ch.nolix.systemtest.webgui.basecontroltool.ControlHtmlBuilderTest;

/**
 * @author Silvan Wyss
 */
final class VerticalStackHtmlBuilderTest extends ControlHtmlBuilderTest<VerticalStackHtmlBuilder, IVerticalStack> {
  /**
   * {@inheritDoc}
   */
  @Override
  protected IVerticalStack createControl() {
    return new VerticalStack();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected VerticalStackHtmlBuilder createTestUnit() {
    return new VerticalStackHtmlBuilder();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected String getExpectedStringRepresentationOfCreatedHtmlElementForNewControl() {
    return "<div />";
  }

  @Test
  void testCase_createHtmlElementForControl_whenContainsChildControls() {
    // setup control
    final var control = createControl().addControls(new Label(), new Label(), new Label());

    // setup testUnit
    final var testUnit = createTestUnit();

    // execute
    final var result = testUnit.createHtmlElementForControl(control);

    // verify
    assertThat(result.getInnerText().isEmpty()).isTrue();
    final var childElements = result.getChildElements();
    assertThat(childElements).hasElementCount(3);
    assertThat(childElements.getStoredAtOneBasedIndex(1).getType()).isEqualTo(HtmlElementTypeCatalog.DIV);
    assertThat(childElements.getStoredAtOneBasedIndex(2).getType()).isEqualTo(HtmlElementTypeCatalog.DIV);
    assertThat(childElements.getStoredAtOneBasedIndex(3).getType()).isEqualTo(HtmlElementTypeCatalog.DIV);
  }
}
