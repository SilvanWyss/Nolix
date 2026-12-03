/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.nodemidschema.databasestructure;

/**
 * @author Silvan Wyss
 */
public final class FieldIndexCatalog {
  public static final int ID_INDEX = 1;

  public static final int SAVE_STAMP_INDEX = 2;

  /**
   * Prevents that an instance of the {@link FieldIndexCatalog} can be created.
   */
  private FieldIndexCatalog() {
  }
}
