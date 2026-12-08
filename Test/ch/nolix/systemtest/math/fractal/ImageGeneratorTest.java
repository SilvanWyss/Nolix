/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.fractal;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.math.fractal.FractalBuilder;
import ch.nolix.system.math.fractal.ImageGenerator;

/**
 * @author Silvan Wyss
 */
final class ImageGeneratorTest {
  @Test
  void testCase_getStoredImage() {
    // setup
    final var fractalBuilder = new FractalBuilder().setWidthInPixel(10).setHeightInPixel(5);
    final var fractal = fractalBuilder.build();
    final var testUnit = ImageGenerator.forFractal(fractal);
    testUnit.waitUntilIsFinished();

    // execute
    final var result = testUnit.getStoredImage();

    // verify
    assertThat(result.getWidth()).isEqualTo(10);
    assertThat(result.getHeight()).isEqualTo(5);
  }
}
