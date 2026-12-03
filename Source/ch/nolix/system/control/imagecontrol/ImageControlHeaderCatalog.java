/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.imagecontrol;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class ImageControlHeaderCatalog {
  public static final String IMAGE_HEADER = PascalCaseVariableNameCatalog.IMAGE;

  public static final String ALTERNATE_TEXT_HEADER = "AlternateText";

  /**
   * Prevents that an instance of the {@link ImageControlHeaderCatalog} can be
   * created.
   */
  private ImageControlHeaderCatalog() {
  }
}
