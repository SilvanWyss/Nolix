/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.itemmenu;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class ItemMenuItemHeaderCatalog {
  public static final String ID_HEADER = PascalCaseVariableNameCatalog.ID;

  public static final String TEXT_HEADER = PascalCaseVariableNameCatalog.TEXT;

  public static final String SELECTION_FLAG_HEADER = "Selected";

  /**
   * Prevents that an instance of the {@link ItemMenuItemHeaderCatalog} can be
   * created.
   */
  private ItemMenuItemHeaderCatalog() {
  }
}
