/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.graphic.image;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import ch.nolix.base.errorcontrol.generalexception.WrapperException;

/**
 * @author Silvan Wyss
 */
public final class BufferedImageCreator {
  /**
   * Prevents that an instance of the {@link BufferedImageCreator} can be
   * created.
   */
  private BufferedImageCreator() {
  }

  /**
   * @param bytes
   * @return a new {@link BufferedImage} from the given bytes
   */
  public static BufferedImage createBufferedImageFromBytes(final byte[] bytes) {
    try {
      return ImageIO.read(new ByteArrayInputStream(bytes));
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * @param filePath
   * @return a new {@link BufferedImage} from the file with the given filePath
   */
  public static BufferedImage createBufferedImageFromFileWithFilePath(final String filePath) {
    try {
      return ImageIO.read(new File(filePath));
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }
}
