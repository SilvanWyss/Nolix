/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.fractal;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.math.bigdecimalmath.ClosedInterval;
import ch.nolix.system.math.fractal.FractalBuilder;

/**
 * @author Silvan Wyss
 */
final class FractalBuilderTest {
  @Test
  void testCase_build() {
    // setup
    final var testUnit = new FractalBuilder();
    testUnit
      .setWidthInPixel(1_200)
      .setHeightInPixel(800)
      .setRealComponentInterval(-1.0, 1.0)
      .setImaginaryComponentInterval(0.5, 2.5)
      .setMaxIterationCount(150)
      .setDecimalPlaces(30);

    // execute
    final var result = testUnit.build();

    // verify
    assertThat(result.getWidthInPixel()).isEqualTo(1_200);
    assertThat(result.getHeightInPixel()).isEqualTo(800);
    assertThat(result.getRealComponentInterval())
      .isEqualTo(ClosedInterval.withMinAndMaxAndDecimalPlaceCount(-1.0, 1.0, 30));
    assertThat(result.getImaginaryComponentInterval())
      .isEqualTo(ClosedInterval.withMinAndMaxAndDecimalPlaceCount(0.5, 2.5, 30));
    assertThat(result.getMaxIterationCount()).isEqualTo(150);
    assertThat(result.getDecimalPlaces()).isEqualTo(30);
  }
}
