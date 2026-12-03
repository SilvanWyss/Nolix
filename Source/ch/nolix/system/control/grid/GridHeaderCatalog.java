/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.grid;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class GridHeaderCatalog {
  public static final String CELL_HEADER = PascalCaseVariableNameCatalog.CELL;

  /**
   * Prevents that an instance of the {@link GridHeaderCatalog} can be created.
   */
  private GridHeaderCatalog() {
  }
}
