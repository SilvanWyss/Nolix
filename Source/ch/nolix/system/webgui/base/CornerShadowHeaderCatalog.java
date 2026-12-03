/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.base;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class CornerShadowHeaderCatalog {
  public static final String CORNER_HEADER = "Corner";

  public static final String LOCATION_HEADER = "Location";

  public static final String SIDE1_THICKNESS_HEADER = "Side1Thickness";

  public static final String SIDE2_THICKNESS_HEADER = "Side2Thickness";

  public static final String BLUR_RADIUS_HEADER = "BlurRadius";

  public static final String COLOR_HEADER = PascalCaseVariableNameCatalog.COLOR;

  /**
   * Prevents that an instance of the {@link CornerShadowHeaderCatalog} can be
   * created.
   */
  private CornerShadowHeaderCatalog() {
  }
}
