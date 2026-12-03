/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlmidschema.sqlschemadtocatalog;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.systemapi.sqlmiddatabasestructure.column.MultiReferenceEntryColumn;
import ch.nolix.systemapi.sqlmiddatabasestructure.table.DataTable;
import ch.nolix.systemapi.sqlmidschema.datatype.DataTypeTypeCatalog;
import ch.nolix.systemapi.sqlschema.model.ColumnDto;
import ch.nolix.systemapi.sqlschema.model.TableDto;

/**
 * @author Silvan Wyss
 */
public final class MultiReferenceEntryTableSqlSchemaDtoCatalog {
  private static final ColumnDto ENTITY_COLUMN_SQL_DTO = //
  new ColumnDto(MultiReferenceEntryColumn.ENTITY_ID.toString(), DataTypeTypeCatalog.TEXT, ImmutableList.createEmpty());

  private static final ColumnDto ENTITY_TABLE_COLUMN_SQL_DTO = //
  new ColumnDto(
    MultiReferenceEntryColumn.ENTITY_TABLE_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  private static final ColumnDto MULTI_REFERENCE_COLUMN_COLUMN_SQL_DTO = //
  new ColumnDto(
    MultiReferenceEntryColumn.MULTI_REFERENCE_COLUMN_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  private static final ColumnDto REFERENCED_ENTITY_COLUMN_SQL_DTO = //
  new ColumnDto(
    MultiReferenceEntryColumn.REFERENCED_ENTITY_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  private static final ColumnDto REFERENCED_ENTITY_TABLE_COLUMN_SQL_DTO = //
  new ColumnDto(
    MultiReferenceEntryColumn.REFERENCED_ENTITY_TABLE_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  public static final TableDto MULTI_REFERENCE_ENTRY_TABLE_SQL_DTO = //
  new TableDto(
    DataTable.MULTI_REFERENCE_ENTRY.toString(),
    ImmutableList.withElements(
      ENTITY_COLUMN_SQL_DTO,
      ENTITY_TABLE_COLUMN_SQL_DTO,
      MULTI_REFERENCE_COLUMN_COLUMN_SQL_DTO,
      REFERENCED_ENTITY_COLUMN_SQL_DTO,
      REFERENCED_ENTITY_TABLE_COLUMN_SQL_DTO));

  /**
   * Prevents that an instance of the
   * {@link MultiReferenceEntryTableSqlSchemaDtoCatalog} can be created.
   */
  private MultiReferenceEntryTableSqlSchemaDtoCatalog() {
  }
}
