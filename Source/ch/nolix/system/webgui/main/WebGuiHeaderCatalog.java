/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class WebGuiHeaderCatalog {
  public static final String TITLE_HEADER = PascalCaseVariableNameCatalog.TITLE;

  public static final String ICON_HEADER = PascalCaseVariableNameCatalog.ICON;

  public static final String BACKGROUND_HEADER = PascalCaseVariableNameCatalog.BACKGROUND;

  public static final String LAYER_HEADER = PascalCaseVariableNameCatalog.LAYER;

  /**
   * Prevents that an instance of the {@link WebGuiHeaderCatalog} can be created.
   */
  private WebGuiHeaderCatalog() {
  }
}
