/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.web.cssmodel.cssproperty;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.web.cssmodel.CssProperty;

/**
 * @author Silvan Wyss
 */
final class CssPropertyTest {
  @Test
  void testCase_toString() {
    // setup
    final var testUnit = CssProperty.withNameAndValue("width", "200px");

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("width: 200px;");
  }
}
