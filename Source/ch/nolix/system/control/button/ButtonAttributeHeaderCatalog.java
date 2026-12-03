/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.button;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class ButtonAttributeHeaderCatalog {
  public static final String ROLE_HEADER = PascalCaseVariableNameCatalog.ROLE;

  public static final String TEXT_HEADER = PascalCaseVariableNameCatalog.TEXT;

  /**
   * Prevents that an instance of the {@link ButtonAttributeHeaderCatalog} can
   * be created.
   */
  private ButtonAttributeHeaderCatalog() {
  }
}
