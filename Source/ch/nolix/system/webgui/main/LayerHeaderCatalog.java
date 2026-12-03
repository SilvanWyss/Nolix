/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class LayerHeaderCatalog {
  public static final String ROLE_HEADER = PascalCaseVariableNameCatalog.ROLE;

  public static final String OPACITY_HEADER = PascalCaseVariableNameCatalog.OPACITY;

  public static final String BACKGROUND_HEADER = PascalCaseVariableNameCatalog.BACKGROUND;

  public static final String CONTENT_ALIGNMENT_HEADER = "ContentAlignment";

  public static final String ROOT_CONTROL_HEADER = "RootControl";

  /**
   * Prevents that an instance of the {@link LayerHeaderCatalog} can be created.
   */
  private LayerHeaderCatalog() {
  }
}
