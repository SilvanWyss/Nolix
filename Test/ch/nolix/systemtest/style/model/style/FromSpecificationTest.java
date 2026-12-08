/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.style.model.style;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.system.style.model.DeepSelectingStyle;
import ch.nolix.system.style.model.SelectingStyle;
import ch.nolix.system.style.model.Style;

/**
 * @author Silvan Wyss
 */
final class FromSpecificationTest {
  @Test
  void testCase_fromSpecification_whenContainsAttachingAttributesAndSubStyles() {
    // setup
    final var specification = ImmutableNode
      .fromString(
        "Style("
        + "AttachingAttribute(test_attaching_attribute_1),"
        + "AttachingAttribute(test_attaching_attribute_2),"
        + "SelectingStyle,"
        + "DeepSelectingStyle"
        + ")");

    // execute
    final var result = Style.fromSpecification(specification);

    // verify
    assertThat(result.getAttachingAttributes().toStrings()).containsExactlyEqualing(
      "test_attaching_attribute_1",
      "test_attaching_attribute_2");
    assertThat(result.getSubStyles()).containsExactlyEqualing(
      SelectingStyle.EMPTY,
      DeepSelectingStyle.EMPTY);
  }

  @Test
  void testCase_fromSpecification_whenIsEmpty() {
    // setup
    final var specification = ImmutableNode.withHeader("Style");

    // execute
    final var result = Style.fromSpecification(specification);

    // verify
    assertThat(result.getAttachingAttributes()).isEmpty();
    assertThat(result.getSubStyles()).isEmpty();
  }
}
