/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.vectortest;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.math.algebra.Vector;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class VectorTest {
  @Test
  void testCase_equals_whenDoesNotEqual() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var vector = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 1.0);

    // execute
    final var result = testUnit.equals(vector);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenEquals() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var vector = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.equals(vector);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_equals_whenIsEmptyAndDoesNotEqual() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;
    final var vector = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 1.0);

    // execute
    final var result = testUnit.equals(vector);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_equals_whenIsEmptyAndEquals() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;
    final var vector = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.equals(vector);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_getEuclidNorm() {
    // setup
    final var testUnit = Vector.withValues(6.0, 8.0);

    // execute
    final var result = testUnit.getEuclidNorm();

    // verify
    assertThat(result).isEqualTo(10.0);
  }

  @ParameterizedTest
  @CsvSource({
  "'0.0; 0.0', 0.0",
  "'1.0; 2.0', 3.0",
  "'5.0; 5.0', 10.0",
  "'0.0; 0.0; 0.0', 0.0",
  "'1.0; 2.0; 3.0', 6.0",
  "'5.0; 5.0; 5.0', 15.0",
  })
  void testCase_getManhattanNorm(final String valueArrayAsString, final double expectedManhattanNorm) {
    final var values = LinkedList.fromArray(valueArrayAsString.split(";")).toDoubleArray(Double::valueOf);

    // setup
    final var testUnit = Vector.withValues(values);

    // execute
    final var result = testUnit.getManhattanNorm();

    // verify
    assertThat(result).isEqualTo(expectedManhattanNorm);
  }

  @Test
  void testCase_getProduct() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.getProduct(2.5);

    // verify
    assertThat(result).hasStringRepresentation("(5.0,12.5,25.0,-7.5,-20.0,0.0)");
  }

  @Test
  void testCase_getProduct_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.getProduct(2.5);

    // verify
    assertThat(result).hasStringRepresentation("()");
  }

  @Test
  void testCase_getSize() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.getSize();

    // verify
    assertThat(result).isEqualTo(6);
  }

  @Test
  void testCase_getSize_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.getSize();

    // verify
    assertThat(result).isEqualTo(0);
  }

  @Test
  void testCase_getSum_1A() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var addend = Vector.withValues(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);

    // execute
    final var result = testUnit.getSum(addend);

    // verify
    assertThat(result).hasStringRepresentation("(2.0,5.0,10.0,-3.0,-8.0,0.0)");
  }

  @Test
  void testCase_getSum_1B() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var addend = Vector.withValues(1.0, 1.0, 1.0, 1.0, 1.0, 1.0);

    // execute
    final var result = testUnit.getSum(addend);

    // verify
    assertThat(result).hasStringRepresentation("(3.0,6.0,11.0,-2.0,-7.0,1.0)");
  }

  @Test
  void testCase_getSum_whenGivenAddendHasNotSameSize() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);
    final var addend = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0);

    // execute & verify
    assertThatRunning(() -> testUnit.getSum(addend))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage(
        "The given Vector '(2.0,5.0,10.0,-3.0,-8.0)' does not have the same size (which is 5) as "
        + "the current Vector (which has the size 6).");
  }

  @Test
  void testCase_getSum_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;
    final var addend = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.getSum(addend);

    // verify
    assertThat(result).hasStringRepresentation("()");
  }

  @Test
  void testCase_toArray() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.toArray();

    // verify
    assertThat(result.length).isEqualTo(6);
    assertThat(result[0]).isEqualTo(2.0);
    assertThat(result[1]).isEqualTo(5.0);
    assertThat(result[2]).isEqualTo(10.0);
    assertThat(result[3]).isEqualTo(-3.0);
    assertThat(result[4]).isEqualTo(-8.0);
    assertThat(result[5]).isEqualTo(0.0);
  }

  @Test
  void testCase_toArray_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.toArray();

    // verify
    assertThat(result.length).isEqualTo(0);
  }

  @Test
  void testCase_toString() {
    // setup
    final var testUnit = Vector.withValues(2.0, 5.0, 10.0, -3.0, -8.0, 0.0);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("(2.0,5.0,10.0,-3.0,-8.0,0.0)");
  }

  @Test
  void testCase_toString_whenIsEmpty() {
    // setup
    final var testUnit = Vector.EMPTY_VECTOR;

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("()");
  }
}
