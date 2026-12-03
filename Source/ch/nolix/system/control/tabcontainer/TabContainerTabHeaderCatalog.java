/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.tabcontainer;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class TabContainerTabHeaderCatalog {
  public static final String HEADER_HEADER = PascalCaseVariableNameCatalog.HEADER;

  public static final String SELECTION_FLAG_HEADER = "Selected";

  public static final String ROOT_CONTROL_HEADER = "RootControl";

  /**
   * Prevents that an instance of the {@link TabContainerTabHeaderCatalog} can be
   * created.
   */
  private TabContainerTabHeaderCatalog() {
  }
}
