/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.arraytool;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.arraytool.ArraySorter;
import ch.nolix.base.foundation.util.FunctionService;

/**
 * @author Silvan Wyss
 */
final class ArraySorterTest {
  @Test
  final void testCase_sortArray_1A() {
    // setup
    final var array = new String[] { "x", "xx", "xxx", "xxxx", "xxxxx", "xxxxxx" };

    // execute
    ArraySorter.sortArray(array, String::length);

    // verify
    assertThat(array[0]).isEqualTo("x");
    assertThat(array[1]).isEqualTo("xx");
    assertThat(array[2]).isEqualTo("xxx");
    assertThat(array[3]).isEqualTo("xxxx");
    assertThat(array[4]).isEqualTo("xxxxx");
    assertThat(array[5]).isEqualTo("xxxxxx");
  }

  @Test
  final void testCase_sortArray_1B() {
    // setup
    final var array = new String[] { "xxxxxx", "xxxxx", "xxxx", "xxx", "xx", "x" };

    // execute
    ArraySorter.sortArray(array, String::length);

    // verify
    assertThat(array[0]).isEqualTo("x");
    assertThat(array[1]).isEqualTo("xx");
    assertThat(array[2]).isEqualTo("xxx");
    assertThat(array[3]).isEqualTo("xxxx");
    assertThat(array[4]).isEqualTo("xxxxx");
    assertThat(array[5]).isEqualTo("xxxxxx");
  }

  @Test
  final void testCase_sortArray_2() {
    // setup
    final var array = //
    new String[] {
    "python",
    "elephant",
    "zebra",
    "lion",
    "shark",
    "jaguar",
    "rhino",
    "crocodile",
    "flamingo",
    "tiger" };

    // execute
    ArraySorter.sortArray(array, FunctionService::getSelf);

    // verify
    assertThat(array[0]).isEqualTo("crocodile");
    assertThat(array[1]).isEqualTo("elephant");
    assertThat(array[2]).isEqualTo("flamingo");
    assertThat(array[3]).isEqualTo("jaguar");
    assertThat(array[4]).isEqualTo("lion");
    assertThat(array[5]).isEqualTo("python");
    assertThat(array[6]).isEqualTo("rhino");
    assertThat(array[7]).isEqualTo("shark");
    assertThat(array[8]).isEqualTo("tiger");
    assertThat(array[9]).isEqualTo("zebra");
  }

  @Test
  final void testCase_sortArray_whenGivenArrayIsEmpty() {
    // setup
    final var array = new String[] {};

    // execute & verify
    assertThatRunning(() -> ArraySorter.sortArray(array, String::length)).doesNotThrowException();
  }
}
