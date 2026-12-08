/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.fractal.fractaltool;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import ch.nolix.system.math.fractal.FractalBuilder;
import ch.nolix.system.math.fractal.FractalTool;

/**
 * @author Silvan Wyss
 */
final class GetSquaredMinMagnitudeForDivergenceTest {
  @Test
  void testCase_getSquaredMinMagnitudeForDivergence_1() {
    // setup
    final var fractalBuilder = new FractalBuilder().setMinMagnitudeForDivergence(1.0).setDecimalPlaces(12);
    final var fractal = fractalBuilder.build();
    final var testUnit = new FractalTool();

    // execute
    final var result = testUnit.getSquaredMinMagnitudeForDivergence(fractal);

    // verify
    final var expectedResult = BigDecimal.valueOf(1.0).setScale(12);
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_getSquaredMinMagnitudeForDivergence_2() {
    // setup
    final var fractalBuilder = new FractalBuilder().setMinMagnitudeForDivergence(2.0).setDecimalPlaces(12);
    final var fractal = fractalBuilder.build();
    final var testUnit = new FractalTool();

    // execute
    final var result = testUnit.getSquaredMinMagnitudeForDivergence(fractal);

    // verify
    final var expectedResult = BigDecimal.valueOf(4.0).setScale(12);
    assertThat(result).isEqualTo(expectedResult);
  }
}
