/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlmidschema.sqlschemadtocatalog;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.systemapi.sqlmiddatabasestructure.column.MultiBackReferenceEntryColumn;
import ch.nolix.systemapi.sqlmiddatabasestructure.table.DataTable;
import ch.nolix.systemapi.sqlmidschema.datatype.DataTypeTypeCatalog;
import ch.nolix.systemapi.sqlschema.model.ColumnDto;
import ch.nolix.systemapi.sqlschema.model.TableDto;

/**
 * @author Silvan Wyss
 */
public final class MultiBackReferenceEntryTableSqlSchemaDtoCatalog {
  private static final ColumnDto ENTITY_COLUMN_SQL_DTO = //
  new ColumnDto(
    MultiBackReferenceEntryColumn.ENTITY_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  private static final ColumnDto MULTI_BACK_REFERENCE_COLUMN_COLUMN_SQL_DTO = //
  new ColumnDto(
    MultiBackReferenceEntryColumn.MULTI_BACK_REFERENCE_COLUMN_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  private static final ColumnDto BACK_REFERENCED_ENTITY_COLUMN_SQL_DTO = //
  new ColumnDto(
    MultiBackReferenceEntryColumn.BACK_REFERENCED_ENTITY_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  public static final TableDto MULTI_BACK_REFERENCE_ENTRY_TABLE_SQL_DTO = //
  new TableDto(
    DataTable.MULTI_BACK_REFERENCE_ENTRY.toString(),
    ImmutableList.withElements(
      ENTITY_COLUMN_SQL_DTO,
      MULTI_BACK_REFERENCE_COLUMN_COLUMN_SQL_DTO,
      BACK_REFERENCED_ENTITY_COLUMN_SQL_DTO));

  /**
   * Prevents that an instance of the
   * {@link MultiBackReferenceEntryTableSqlSchemaDtoCatalog} can be created.
   */
  private MultiBackReferenceEntryTableSqlSchemaDtoCatalog() {
  }
}
