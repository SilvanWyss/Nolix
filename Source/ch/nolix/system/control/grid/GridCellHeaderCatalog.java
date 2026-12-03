/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.grid;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class GridCellHeaderCatalog {
  public static final String ROW_INDEX_HEADER = PascalCaseVariableNameCatalog.ROW_INDEX;

  public static final String COLUMN_INDEX_HEADER = PascalCaseVariableNameCatalog.COLUMN_INDEX;

  public static final String CONTROL_HEADER = "Control";

  /**
   * Prevents that an instance of the {@link GridCellHeaderCatalog} can be
   * created.
   */
  private GridCellHeaderCatalog() {
  }
}
