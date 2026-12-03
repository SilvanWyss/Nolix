/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;

/**
 * @author Silvan Wyss
 */
public final class GeneralEntity extends AbstractBaseEntity {
  private final String tableName;

  /**
   * Creates a new {@link GeneralEntity} with the given table.
   * 
   * @param table
   */
  private GeneralEntity(final Table<GeneralEntity> table) {
    tableName = table.getName();
  }

  /**
   * @param table
   * @return a new {@link GeneralEntity} for the given table
   */
  public static GeneralEntity forTable(final Table<GeneralEntity> table) {
    return new GeneralEntity(table);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getParentTableName() {
    return tableName;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  ExtendedIterable<AbstractField> findFields() {
    return FieldFromTableCreator.createFieldsFromTable(getStoredParentTable());
  }
}
