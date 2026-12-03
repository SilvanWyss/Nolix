/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.controlstyle;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class ControlHeadStyleAttributeHeaderCatalog {
  public static final String OPACITY_HEADER = PascalCaseVariableNameCatalog.OPACITY;

  public static final String FONT_HEADER = PascalCaseVariableNameCatalog.FONT;

  public static final String BOLD_TEXT_FLAG_HEADER = "BoldText";

  public static final String TEXT_SIZE_HEADER = PascalCaseVariableNameCatalog.TEXT_SIZE;

  public static final String TEXT_COLOR_HEADER = PascalCaseVariableNameCatalog.TEXT_COLOR;

  public static final String TEXT_LINE_DECORATION_HEADER = "TextLineDecoration";

  /**
   * Prevents that an instance of the
   * {@link ControlHeadStyleAttributeHeaderCatalog} can be created.
   */
  private ControlHeadStyleAttributeHeaderCatalog() {
  }
}
