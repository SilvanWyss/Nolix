/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.base.absoluteorrelativeint;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.system.webgui.base.AbsoluteOrRelativeInt;

/**
 * @author Silvan Wyss
 */
final class FromSpecificationTest {
  @Test
  void testCase_fromSpecification_whenGivenSpecificationSpecifiesAPercentage() {
    // setup
    final var specification = ImmutableNode.fromString("Width(20%)");

    // execute
    final var result = AbsoluteOrRelativeInt.fromSpecification(specification);

    // verify
    assertThat(result.isRelative()).isTrue();
    assertThat(result.getPercentage()).isEqualTo(0.2);
  }

  @Test
  void testCase_fromSpecification_whenGivenSpecificationSpecifiesAValue() {
    // setup
    final var specification = ImmutableNode.fromString("Width(500)");

    // execute
    final var result = AbsoluteOrRelativeInt.fromSpecification(specification);

    // verify
    assertThat(result.isAbsolute()).isTrue();
    assertThat(result.getAbsoluteValue()).isEqualTo(500);
  }
}
