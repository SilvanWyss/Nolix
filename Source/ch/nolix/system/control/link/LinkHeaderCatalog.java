/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.link;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class LinkHeaderCatalog {
  public static final String DISPLAY_TEXT_HEADER = "DisplayText";

  public static final String TARGET_HEADER = PascalCaseVariableNameCatalog.TARGET;

  public static final String URL_HEADER = PascalCaseVariableNameCatalog.URL;

  /**
   * Prevents that an instance of the {@link LinkHeaderCatalog} can be created.
   */
  private LinkHeaderCatalog() {
  }
}
