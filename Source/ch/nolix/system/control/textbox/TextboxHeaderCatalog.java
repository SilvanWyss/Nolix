/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.textbox;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class TextboxHeaderCatalog {
  public static final String TEXT_HEADER = PascalCaseVariableNameCatalog.TEXT;

  public static final String TEXT_MODE_HEADER = "TextMode";

  /**
   * Prevents that an instance of the {@link TextboxHeaderCatalog} can be created.
   */
  private TextboxHeaderCatalog() {
  }
}
