/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class ControlHeaderCatalog {
  public static final String PRESENCE_HEADER = "Presence";

  public static final String MIN_WIDTH_HEADER = "MinWidth";

  public static final String MIN_HEIGHT_HEADER = "MinHeight";

  public static final String MAX_WIDTH_HEADER = "MaxWidth";

  public static final String MAX_HEIGHT_HEADER = "MaxHeight";

  public static final String CURSOR_ICON_HEADER = PascalCaseVariableNameCatalog.CURSOR_ICON;

  /**
   * Prevents that an instance of the {@link ControlHeaderCatalog} can be created.
   */
  private ControlHeaderCatalog() {
  }
}
