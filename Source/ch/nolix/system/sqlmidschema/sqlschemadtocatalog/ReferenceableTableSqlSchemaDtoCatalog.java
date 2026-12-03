/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlmidschema.sqlschemadtocatalog;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.systemapi.sqlmiddatabasestructure.column.ReferenceableTableColumn;
import ch.nolix.systemapi.sqlmiddatabasestructure.table.SchemaTable;
import ch.nolix.systemapi.sqlmidschema.datatype.DataTypeTypeCatalog;
import ch.nolix.systemapi.sqlschema.model.ColumnDto;
import ch.nolix.systemapi.sqlschema.model.TableDto;

/**
 * @author Silvan Wyss
 */
public final class ReferenceableTableSqlSchemaDtoCatalog {
  private static final ColumnDto PARENT_BASE_REFERENCE_COLUMN_ID_SQL_DTO = //
  new ColumnDto(
    ReferenceableTableColumn.PARENT_BASE_REFERENCE_COLUMN_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  private static final ColumnDto REFERENCEABLE_TABLE_ID_SQL_DTO = //
  new ColumnDto(
    ReferenceableTableColumn.REFERENCEABLE_TABLE_ID.toString(),
    DataTypeTypeCatalog.TEXT,
    ImmutableList.createEmpty());

  public static final TableDto REFERENCEABLE_TABLE_TABLE_SQL_DTO = //
  new TableDto(
    SchemaTable.REFERENCEABLE_TABLE.toString(),
    ImmutableList.withElements(PARENT_BASE_REFERENCE_COLUMN_ID_SQL_DTO, REFERENCEABLE_TABLE_ID_SQL_DTO));

  /**
   * Prevents that an instance of the
   * {@link ReferenceableTableSqlSchemaDtoCatalog} can be created.
   */
  private ReferenceableTableSqlSchemaDtoCatalog() {
  }
}
