/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.main.basiccalculator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.math.basic.BasicCalculator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;

/**
 * @author Silvan Wyss
 */
final class GetAverageTest {
  @Test
  void testCase_getAverage() {
    // setup
    final var values = ImmutableList.withElements(80.0, 90.0, 100.0, 110.0, 120.0);
    final var testUnit = new BasicCalculator();

    // execute
    final var result = testUnit.getAverage(values);

    // verify
    assertThat(result).isEqualTo(100.0);
  }

  @Test
  void testCase_getAverage_whenGivenIterableIsEmpty() {
    // setup
    final ImmutableList<Double> values = ImmutableList.createEmpty();
    final var testUnit = new BasicCalculator();

    // execute
    assertThatRunning(() -> testUnit.getAverage(values))
      .throwsException()
      .ofType(EmptyArgumentException.class)
      .withMessageThatMatches("The given values is empty.");
  }
}
