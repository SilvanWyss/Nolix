/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.arraymapper;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.arraymapper.ArrayMapper;
import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.foundation.linkedlist.SimpleLinkedList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;

/**
 * @author Silvan Wyss
 */
final class ToDoubleArrayTest {
  @Test
  void testCase_toDoubleArray_whenGivenDoubleMapperIsNull() {
    // setup
    final Iterable<String> iterable = ImmutableList.createEmpty();
    final var testUnit = new ArrayMapper();

    // execute & verify
    assertThatRunning(() -> testUnit.toDoubleArray(iterable, 0, null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessageThatMatches("The given double mapper is null.");
  }

  @Test
  void testCase_toDoubleArray_whenGivenIterableContainsNonNullAndNullElements() {
    // setup
    final Iterable<String> iterable = SimpleLinkedList.withElements("x", "xx", "xxx", null, null, null);
    final var testUnit = new ArrayMapper();

    // execute
    final var result = testUnit.toDoubleArray(iterable, 6, e -> e.length() + 0.5);

    // verify
    assertThat(result.length).isEqualTo(6);
    assertThat(result[0]).isEqualTo(1.5);
    assertThat(result[1]).isEqualTo(2.5);
    assertThat(result[2]).isEqualTo(3.5);
    assertThat(result[3]).isEqualTo(0.0);
    assertThat(result[4]).isEqualTo(0.0);
    assertThat(result[5]).isEqualTo(0.0);
  }

  @Test
  void testCase_toDoubleArray_whenGivenIterableIsNullAndGivenNIs0() {
    // setup
    final Iterable<String> iterable = null;
    final var testUnit = new ArrayMapper();

    // execute
    final var result = testUnit.toDoubleArray(iterable, 0, e -> e.length() + 0.5);

    // verify
    assertThat(result.length).isEqualTo(0);
  }

  @Test
  void testCase_toDoubleArray_whenGivenIterableIsNullAndGivenNIs10() {
    // setup
    final Iterable<String> iterable = null;
    final var testUnit = new ArrayMapper();

    // execute & verify
    assertThatRunning(() -> testUnit.toDoubleArray(iterable, 10, e -> e.length() + 0.5))
      .throwsException()
      .ofType(UnequalArgumentException.class);
  }
}
