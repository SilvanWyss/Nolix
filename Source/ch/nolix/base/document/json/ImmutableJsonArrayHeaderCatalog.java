/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.document.json;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class ImmutableJsonArrayHeaderCatalog {
  public static final String NODE_HEADER = PascalCaseVariableNameCatalog.ARRAY;

  /**
   * Prevents that an instance of the {@link ImmutableJsonArrayHeaderCatalog} can
   * be created.
   */
  private ImmutableJsonArrayHeaderCatalog() {
  }
}
