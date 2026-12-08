/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.web.cssmodel;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.web.cssmodel.CssProperty;
import ch.nolix.base.web.cssmodel.CssRule;

/**
 * @author Silvan Wyss
 */
final class CssRuleTest {
  @Test
  void testCase_withPrefixedSelector() {
    // setup
    final var property1 = CssProperty.withNameAndValue("n1", "v1");
    final var property2 = CssProperty.withNameAndValue("n2", "v2");
    final var testUnit = CssRule.withSelectorAndProperties("div", property1, property2);

    // execute
    final var result = testUnit.withPrefixedSelector("#my_id ");

    // Verifies the selector of the result.
    assertThat(result.getSelector()).isEqualTo("#my_id div");

    // Verifies the properties of the result.
    final var properties = result.getProperties();
    assertThat(properties).contains(property1);
    assertThat(properties).contains(property2);
  }
}
