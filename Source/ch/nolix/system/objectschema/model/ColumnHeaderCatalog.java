/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.model;

import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;

/**
 * @author Silvan Wyss
 */
public final class ColumnHeaderCatalog {
  public static final String INITIAL_HEADER = StringCatalog.PASCAL_CASE_DEFAULT;

  /**
   * Prevents that an instance of the {@link ColumnHeaderCatalog} can be created.
   */
  private ColumnHeaderCatalog() {
  }
}
