/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.sqlmidschema.schemawriter;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.database.databaseproperty.DataType;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.midschema.model.ColumnDto;
import ch.nolix.systemapi.midschema.model.TableDto;
import ch.nolix.systemapi.midschema.structure.ColumnIdentification;
import ch.nolix.systemapi.midschema.structure.TableIdentification;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public interface ISchemaDataWriter {
  /**
   * Adds the statements to add the given column to the given table.
   * 
   * @param table
   * @param column
   */
  void addColumn(TableIdentification table, ColumnDto column);

  /**
   * Adds the statements to add the given table.
   * 
   * @param table
   */
  void addTable(TableDto table);

  /**
   * Adds the statement to delete the column with the given columnName from the
   * given table.
   * 
   * @param table
   * @param columnName
   */
  void deleteColumn(TableIdentification table, String columnName);

  /**
   * Adds the statement to delete the table with the given tableName.
   * 
   * @param tableName
   */
  void deleteTable(String tableName);

  /**
   * Adds the statement to rename the column with the given columnName of the
   * table with the given tableName to the given newColumnName.
   * 
   * @param tableName
   * @param columnName
   * @param newColumnName
   */
  void renameColumn(String tableName, String columnName, String newColumnName);

  /**
   * Adds the statement to rename the table with the given tableName to the given
   * newTableName.
   * 
   * @param tableName
   * @param newTableName
   */
  void renameTable(String tableName, String newTableName);

  /**
   * Adds the statements to set the given fieldType, dataType,
   * referenceableTableIds and backReferenceableColumnIds as content model of the
   * given column of the given table.
   * 
   * @param table
   * @param column
   * @param fieldType
   * @param dataType
   * @param referenceableTableIds
   * @param backReferenceableColumnIds
   */
  void setContentModel(
    TableIdentification table,
    ColumnIdentification column,
    FieldType fieldType,
    DataType dataType,
    ExtendedIterable<String> referenceableTableIds,
    ExtendedIterable<String> backReferenceableColumnIds);

  /**
   * Adds the statement to set the given schemaTimestamp.
   * 
   * @param schemaTimestamp
   */
  void setSchemaTimestamp(ITime schemaTimestamp);
}
