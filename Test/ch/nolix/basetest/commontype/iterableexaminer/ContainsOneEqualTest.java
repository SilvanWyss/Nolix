/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.iterableexaminer;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.iterableexaminer.IterableExaminer;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.foundation.linkedlist.SimpleLinkedList;
import ch.nolix.baseapi.document.node.Node;

/**
 * @author Silvan Wyss
 */
final class ContainsOneEqualTest {
  @Test
  void testCase_containsOneEqual_whenContainOneEqualElement() {
    // setup
    final var iterable = //
    SimpleLinkedList.withElements(
      ImmutableNode.withHeader("a"),
      ImmutableNode.withHeader("b"),
      ImmutableNode.withHeader("c"),
      ImmutableNode.withHeader("d"));
    final var testUnit = new IterableExaminer();

    // execute
    final var result = testUnit.containsOneEqual(iterable, ImmutableNode.withHeader("c"));

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_containsOneEqual_whenContainTwoEqualElements() {
    // setup
    final var iterable = //
    SimpleLinkedList.withElements(
      ImmutableNode.withHeader("a"),
      ImmutableNode.withHeader("b"),
      ImmutableNode.withHeader("c"),
      ImmutableNode.withHeader("c"),
      ImmutableNode.withHeader("d"));
    final var testUnit = new IterableExaminer();

    // execute
    final var result = testUnit.containsOneEqual(iterable, ImmutableNode.withHeader("c"));

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_containsOneEqual_whenDoesNotContainEqualElement() {
    // setup
    final var iterable = //
    SimpleLinkedList.withElements(
      ImmutableNode.withHeader("a"),
      ImmutableNode.withHeader("b"),
      ImmutableNode.withHeader("c"),
      ImmutableNode.withHeader("d"));
    final var testUnit = new IterableExaminer();

    // execute
    final var result = testUnit.containsOneEqual(iterable, ImmutableNode.withHeader("z"));

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_containsOneEqual_whenIsEmpty() {
    // setup
    final Iterable<Node<?>> iterable = SimpleLinkedList.createEmpty();
    final var testUnit = new IterableExaminer();

    // execute
    final var result = testUnit.containsOneEqual(iterable, ImmutableNode.withHeader("a"));

    // verify
    assertThat(result).isFalse();
  }
}
