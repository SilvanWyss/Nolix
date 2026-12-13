/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.iterableexaminer;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.iterableexaminer.IterableExaminer;
import ch.nolix.base.foundation.linkedlist.SimpleLinkedList;

/**
 * @author Silvan Wyss
 */
final class ContainsOnlyTest {
  @Test
  void testCase_containsOnly_whenContainGivenElementAndOtherElements() {
    // setup
    final var zebra = "zebra";
    final Iterable<String> iterable = SimpleLinkedList.withElements("antelope", "crocodile", "elephant", "lion", zebra);
    final var testUnit = new IterableExaminer();

    // execute
    final var result = testUnit.containsOnly(iterable, zebra);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_containsOnly_whenContainGivenElementOnly() {
    // setup
    final var zebra = "zebra";
    final Iterable<String> iterable = SimpleLinkedList.withElements(zebra, zebra, zebra, zebra, zebra);
    final var testUnit = new IterableExaminer();
  
    // execute
    final var result = testUnit.containsOnly(iterable, zebra);
  
    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_containsOnly_whenDoesNotContainGivenElement() {
    // setup
    final var zebra = "zebra";
    final Iterable<String> iterable = SimpleLinkedList.withElements("antelope", "crocodile", "elephant", "lion");
    final var testUnit = new IterableExaminer();
  
    // execute
    final var result = testUnit.containsOnly(iterable, zebra);
  
    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_containsOnly_whenIsEmpty() {
    // setup
    final var zebra = "zebra";
    final Iterable<String> iterable = SimpleLinkedList.createEmpty();
    final var testUnit = new IterableExaminer();

    // execute
    final var result = testUnit.containsOnly(iterable, zebra);

    // verify
    assertThat(result).isFalse();
  }
}
