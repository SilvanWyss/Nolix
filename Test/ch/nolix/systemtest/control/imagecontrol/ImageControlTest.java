/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.control.imagecontrol;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotContainElementException;
import ch.nolix.system.control.imagecontrol.ImageControl;
import ch.nolix.system.graphic.color.X11ColorCatalog;
import ch.nolix.system.graphic.image.MutableImage;
import ch.nolix.systemapi.control.imagecontrol.IImageControl;
import ch.nolix.systemtest.webgui.main.ControlTest;

/**
 * @author Silvan Wyss
 */
final class ImageControlTest extends ControlTest<IImageControl> {
  /**
   * {@inheritDoc}
   */
  @Override
  protected IImageControl createTestUnit() {
    return new ImageControl();
  }

  @Test
  void testCase_getStoredImage_whenContainsMutableImage() {
    // setup
    final var mutableImage = MutableImage.withWidthAndHeightAndColor(16, 16, X11ColorCatalog.WHITE);
    final var testUnit = new ImageControl();
    testUnit.setImage(mutableImage);

    // execute
    final var result = testUnit.getStoredImage();

    // verify
    assertThat(result).is(mutableImage);
  }

  @Test
  void testCase_getStoredImage_whenIsEmpty() {
    // setup
    final var testUnit = new ImageControl();

    // setup verification
    assertThat(testUnit.isEmpty()).isTrue();

    // execute & verify
    assertThatRunning(testUnit::getStoredImage).throwsException().ofType(ArgumentDoesNotContainElementException.class);
  }
}
