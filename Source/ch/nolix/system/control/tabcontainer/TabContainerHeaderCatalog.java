/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.tabcontainer;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class TabContainerHeaderCatalog {
  public static final String TAB_HEADER = PascalCaseVariableNameCatalog.TAB;

  public static final String MENU_BUTTON_STYLE_HEADER = "MenuButtonStyle";

  /**
   * Prevents that an instance of the {@link TabContainerHeaderCatalog} can be
   * created.
   */
  private TabContainerHeaderCatalog() {
  }
}
