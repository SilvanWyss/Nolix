/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.style.stylable;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class StylableElementHeaderCatalog {
  public static final String ID_HEADER = PascalCaseVariableNameCatalog.ID;

  public static final String TOKEN_HEADER = PascalCaseVariableNameCatalog.TOKEN;

  /**
   * Prevents that an instance of the {@link StylableElementHeaderCatalog} can be
   * created.
   */
  private StylableElementHeaderCatalog() {
  }
}
