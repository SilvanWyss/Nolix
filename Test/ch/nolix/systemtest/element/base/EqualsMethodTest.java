/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.element.base;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.system.element.base.AbstractElement;

/**
 * @author Silvan Wyss
 */
final class EqualsMethodTest {
  @Test
  void testCase_equals_whenGivenObjectIsAVoidObject() {
    // setup
    final Object object = new VoidObject();
    final var testUnit = new AbstractElement() {
      @Override
      public ExtendedIterable<Node<?>> getAttributes() {
        return ImmutableList.withElements(ImmutableNode.withHeader("my_flag"));
      }
    };

    // execute
    final var result = testUnit.equals(object);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenGivenObjectIsNull() {
    // setup
    final var testUnit = new AbstractElement() {
      @Override
      public ExtendedIterable<Node<?>> getAttributes() {
        return ImmutableList.withElements(ImmutableNode.withHeader("my_flag"));
      }
    };

    // execute
    final var result = testUnit.equals(null);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenGivenObjectIsTheSame() {
    // setup
    final var testUnit = new AbstractElement() {
      @Override
      public ExtendedIterable<Node<?>> getAttributes() {
        return ImmutableList.withElements(ImmutableNode.withHeader("my_flag"));
      }
    };

    // execute
    final var result = testUnit.equals(testUnit);

    // verify
    assertThat(result).isTrue();
  }
}
