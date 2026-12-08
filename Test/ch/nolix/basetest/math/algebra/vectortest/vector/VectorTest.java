/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.algebra.vectortest.vector;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.math.algebra.Vector;

/**
 * @author Silvan Wyss
 */
final class VectorTest {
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
}
