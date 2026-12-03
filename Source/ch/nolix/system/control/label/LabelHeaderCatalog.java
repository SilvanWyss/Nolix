/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.label;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class LabelHeaderCatalog {
  public static final String ROLE_HEADER = PascalCaseVariableNameCatalog.ROLE;

  public static final String TEXT_HEADER = PascalCaseVariableNameCatalog.TEXT;

  /**
   * Prevents that an instance of the {@link LabelHeaderCatalog} can be created.
   */
  private LabelHeaderCatalog() {
  }
}
