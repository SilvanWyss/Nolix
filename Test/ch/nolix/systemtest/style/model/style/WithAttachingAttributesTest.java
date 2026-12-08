/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.style.model.style;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.style.model.Style;

/**
 * @author Silvan Wyss
 */
final class WithAttachingAttributesTest {
  @Test
  void testCase_withAttachingAttributes_whenContainsAny() {
    // setup
    final var testUnit = Style.EMPTY.withAttachingAttributes("p1(v1)", "p2(v2)");

    // execute
    final var result = testUnit.withAttachingAttributes("p3(v3)", "p4(v4)");

    // verify
    assertThat(result.getAttachingAttributes().toStrings())
      .containsExactlyEqualing(
        "p1(v1)",
        "p2(v2)",
        "p3(v3)",
        "p4(v4)");
    assertThat(result.getSubStyles()).isEmpty();
  }

  @Test
  void testCase_withAttachingAttributes_whenIsEmpty() {
    // setup
    final var testUnit = Style.EMPTY;

    // execute
    final var result = testUnit.withAttachingAttributes("p1(v1)", "p2(v2)");

    // verify
    assertThat(result.getAttachingAttributes()
      .toStrings())
      .containsExactlyEqualing("p1(v1)", "p2(v2)");
    assertThat(result.getSubStyles()).isEmpty();
  }
}
