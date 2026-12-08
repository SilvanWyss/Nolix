/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.style.model;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.element.mutableelement.AbstractMutableElementWithProperties;
import ch.nolix.system.graphic.image.ImmutableImage;
import ch.nolix.system.style.model.SelectingStyle;

/**
 * @author Silvan Wyss
 */
final class SelectingStyleTest {
  @Test
  void testCase_selectsChildElements() {
    // setup
    final var testUnit = SelectingStyle.EMPTY;

    // execute
    final var result = testUnit.selectsChildElements();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_selectsElement_whenHasSelectorIdAndTheGivenElementDoesNotHaveId() {
    // setup mockStylableElement
    final var mockStylableElement = new MockStylableElement();

    // setup testUnit
    final var testUnit = SelectingStyle.EMPTY.withSelectorId("x");

    // setup verification
    assertThat(mockStylableElement.hasId()).isFalse();

    // execute
    final var result = testUnit.selectsElement(mockStylableElement);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_selectsElement_whenHasSelectorIdAndTheGivenElementHasOtherId() {
    // setup mockStylableElement
    final var mockStylableElement = new MockStylableElement();
    mockStylableElement.setId("x");

    // setup
    final var testUnit = SelectingStyle.EMPTY.withSelectorId("y");

    // setup verification
    assertThat(mockStylableElement.hasId());

    // execute
    final var result = testUnit.selectsElement(mockStylableElement);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_selectsElement_whenHasSelectorIdAndTheGivenElementHasThatId() {
    // setup mockStylableElement
    final var mockStylableElement = new MockStylableElement();
    mockStylableElement.setId("x");

    // setup
    final var testUnit = SelectingStyle.EMPTY.withSelectorId("x");

    // setup verification
    assertThat(mockStylableElement.hasId()).isTrue();

    // execute
    final var result = testUnit.selectsElement(mockStylableElement);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_selectsElement_whenHasSelectorTypeAndTheGivenElementIsOfASubType() {
    // setup mockStylableElement
    final var mockStylableElement = new MockStylableElement();

    // setup testUnit
    final var testUnit = SelectingStyle.EMPTY.withSelectorType(AbstractMutableElementWithProperties.class);

    // execute
    final var result = testUnit.selectsElement(mockStylableElement);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_selectsElement_whenHasSelectorTypeAndTheGivenElementIsOfAnotherType() {
    // setup mockStylableElement
    final var mockStylableElement = new MockStylableElement();

    // setup testUnit
    final var testUnit = SelectingStyle.EMPTY.withSelectorType(ImmutableImage.class);

    // execute
    final var result = testUnit.selectsElement(mockStylableElement);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_selectsElement_whenHasSelectorTypeAndTheGivenElementIsOfTheSameType() {
    // setup mockStylableElement
    final var mockStylableElement = new MockStylableElement();

    // setup testUnit
    final var testUnit = SelectingStyle.EMPTY.withSelectorType(MockStylableElement.class);

    // execute
    final var result = testUnit.selectsElement(mockStylableElement);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_skipsChildElements() {
    // setup
    final var testUnit = SelectingStyle.EMPTY;

    // execute
    final var result = testUnit.skipsChildElements();

    // verify
    assertThat(result).isTrue();
  }
}
