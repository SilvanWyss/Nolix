/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.math.stochastic;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.math.stochastic.ArModel;

/**
 * @author Silvan Wyss
 */
final class ArModelTest {
  @Test
  void testCase_constructor_1() {
    // execute
    final double[] inputValues = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
    final var arModel = ArModel.withOrderAndInputValues(1, inputValues);

    // verify
    assertThat(arModel.getForecast(1)).withMaxDeviation(0.01).isEqualTo(11.0);
    assertThat(arModel.getForecast(2)).withMaxDeviation(0.01).isEqualTo(12.0);
    assertThat(arModel.getForecast(3)).withMaxDeviation(0.01).isEqualTo(13.0);
    assertThat(arModel.getForecast(4)).withMaxDeviation(0.01).isEqualTo(14.0);
  }

  @Test
  void testCase_constructor_2() {
    // execute
    final double[] inputValues = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
    final var arModel = ArModel.withOrderAndInputValues(2, inputValues);

    // verify
    assertThat(arModel.getForecast(1)).withMaxDeviation(0.01).isEqualTo(11.0);
    assertThat(arModel.getForecast(2)).withMaxDeviation(0.01).isEqualTo(12.0);
    assertThat(arModel.getForecast(3)).withMaxDeviation(0.01).isEqualTo(13.0);
    assertThat(arModel.getForecast(4)).withMaxDeviation(0.01).isEqualTo(14.0);
  }

  @Test
  void testCase_constructor_3() {
    // execute
    final double[] inputValues = { 1, 2, 1, 2, 1, 2, 1, 2, 1, 2 };
    final var arModel = ArModel.withOrderAndInputValues(2, inputValues);

    // verify
    assertThat(arModel.getForecast(1)).withMaxDeviation(0.01).isEqualTo(1.0);
    assertThat(arModel.getForecast(2)).withMaxDeviation(0.01).isEqualTo(2.0);
    assertThat(arModel.getForecast(3)).withMaxDeviation(0.01).isEqualTo(1.0);
    assertThat(arModel.getForecast(4)).withMaxDeviation(0.01).isEqualTo(2.0);
  }

  @Test
  void testCase_constructor_4() {
    // execute
    final double[] inputValues = { 1, 2, 1, 2, 1, 2, 1, 2, 1, 2 };
    final var arModel = ArModel.withOrderAndInputValues(3, inputValues);

    // verify
    assertThat(arModel.getForecast(1)).withMaxDeviation(0.01).isEqualTo(1.0);
    assertThat(arModel.getForecast(2)).withMaxDeviation(0.01).isEqualTo(2.0);
    assertThat(arModel.getForecast(3)).withMaxDeviation(0.01).isEqualTo(1.0);
    assertThat(arModel.getForecast(4)).withMaxDeviation(0.01).isEqualTo(2.0);
  }

  @Test
  void testCase_constructor_5() {
    // execute
    final double[] inputValues = { 1, 2, 3, 1, 2, 3, 1, 2, 3, 1, 2, 3, 1, 2, 3 };
    final var arModel = ArModel.withOrderAndInputValues(3, inputValues);

    // verify
    assertThat(arModel.getForecast(1)).withMaxDeviation(0.01).isEqualTo(1.0);
    assertThat(arModel.getForecast(2)).withMaxDeviation(0.01).isEqualTo(2.0);
    assertThat(arModel.getForecast(3)).withMaxDeviation(0.01).isEqualTo(3.0);
    assertThat(arModel.getForecast(4)).withMaxDeviation(0.01).isEqualTo(1.0);
    assertThat(arModel.getForecast(5)).withMaxDeviation(0.01).isEqualTo(2.0);
    assertThat(arModel.getForecast(6)).withMaxDeviation(0.01).isEqualTo(3.0);
  }

  @Test
  void testCase_constructor_6() {
    // execution
    final double[] inputValues = { 1, 2, 3, 1, 2, 3, 1, 2, 3, 1, 2, 3, 1, 2, 3 };
    final var arModel = ArModel.withOrderAndInputValues(4, inputValues);

    // verify
    assertThat(arModel.getForecast(1)).withMaxDeviation(0.01).isEqualTo(1.0);
    assertThat(arModel.getForecast(2)).withMaxDeviation(0.01).isEqualTo(2.0);
    assertThat(arModel.getForecast(3)).withMaxDeviation(0.01).isEqualTo(3.0);
    assertThat(arModel.getForecast(4)).withMaxDeviation(0.01).isEqualTo(1.0);
    assertThat(arModel.getForecast(5)).withMaxDeviation(0.01).isEqualTo(2.0);
    assertThat(arModel.getForecast(6)).withMaxDeviation(0.01).isEqualTo(3.0);
  }
}
