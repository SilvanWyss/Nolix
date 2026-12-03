/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class ContainerHeaderCatalog {
  public static final String ROLE_HEADER = PascalCaseVariableNameCatalog.ROLE;

  /**
   * Prevents that an instance of the {@link ContainerHeaderCatalog} can be
   * created.
   */
  private ContainerHeaderCatalog() {
  }
}
