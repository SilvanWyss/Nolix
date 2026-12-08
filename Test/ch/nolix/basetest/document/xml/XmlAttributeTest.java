/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.xml;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.xml.XmlAttribute;

/**
 * @author Silvan Wyss
 */
final class XmlAttributeTest {
  @Test
  void testCase_constructor() {
    // execute
    final var result = XmlAttribute.withNameAndValue("color", "green");

    // verify
    assertThat(result.getName()).isEqualTo("color");
    assertThat(result.getValue()).isEqualTo("green");
  }

  @Test
  void testCase_toString() {
    // setup
    final var xmlAttribute = XmlAttribute.withNameAndValue("color", "green");

    // execute
    final var result = xmlAttribute.toString();

    // verify
    assertThat(result).isEqualTo("color='green'");
  }
}
