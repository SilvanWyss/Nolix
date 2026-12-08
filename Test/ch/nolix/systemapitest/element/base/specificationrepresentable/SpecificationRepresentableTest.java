/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapitest.element.base.specificationrepresentable;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.systemapi.element.base.SpecificationRepresentable;

/**
 * @author Silvan Wyss
 */
final class SpecificationRepresentableTest {
  @Test
  void testCase_toFormattedString() {
    // setup
    final var specification = ImmutableNode.withHeaderAndChildNodes("a", "b", "c");
    final var testUnit = Mockito.mock(SpecificationRepresentable.class);
    Mockito.when(testUnit.toFormattedString()).thenCallRealMethod();
    Mockito.doReturn(specification).when(testUnit).getSpecification();

    // execute
    final var result = testUnit.toFormattedString();

    // verify
    assertThat(result).isEqualTo(specification.toFormattedString());
  }
}
