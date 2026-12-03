/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlmidschema.sqlschemadtocatalog;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.systemapi.sqlmiddatabasestructure.column.ColumnColumn;
import ch.nolix.systemapi.sqlmiddatabasestructure.column.TableColumn;
import ch.nolix.systemapi.sqlmiddatabasestructure.table.SchemaTable;
import ch.nolix.systemapi.sqlmidschema.datatype.DataTypeTypeCatalog;
import ch.nolix.systemapi.sqlschema.model.ColumnDto;
import ch.nolix.systemapi.sqlschema.model.TableDto;

/**
 * @author Silvan Wyss
 */
public final class ColumnTableSqlSchemaDtoCatalog {
  private static final ColumnDto ID_SQL_DTO = //
  new ColumnDto(TableColumn.ID.toString(), DataTypeTypeCatalog.TEXT, ImmutableList.createEmpty());

  private static final ColumnDto PARENT_TABLE_ID_SQL_DTO = //
  new ColumnDto(ColumnColumn.PARENT_TABLE_ID.toString(), DataTypeTypeCatalog.TEXT, ImmutableList.createEmpty());

  private static final ColumnDto NAME_SQL_DTO = //
  new ColumnDto(ColumnColumn.NAME.toString(), DataTypeTypeCatalog.TEXT, ImmutableList.createEmpty());

  private static final ColumnDto FIELD_TYPE_SQL_DTO = //
  new ColumnDto(ColumnColumn.FIELD_TYPE.toString(), DataTypeTypeCatalog.TEXT, ImmutableList.createEmpty());

  private static final ColumnDto DATA_TYPE_SQL_DTO = //
  new ColumnDto(ColumnColumn.DATA_TYPE.toString(), DataTypeTypeCatalog.TEXT, ImmutableList.createEmpty());

  public static final TableDto COLUMN_TABLE_SQL_DTO = //
  new TableDto(
    SchemaTable.COLUMN.toString(),
    ImmutableList.withElements(
      ID_SQL_DTO,
      PARENT_TABLE_ID_SQL_DTO,
      NAME_SQL_DTO,
      FIELD_TYPE_SQL_DTO,
      DATA_TYPE_SQL_DTO));

  /**
   * Prevents that an instance of the {@link ColumnTableSqlSchemaDtoCatalog} can
   * be created.
   */
  private ColumnTableSqlSchemaDtoCatalog() {
  }
}
