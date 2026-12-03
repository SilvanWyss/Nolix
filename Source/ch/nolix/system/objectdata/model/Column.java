/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IColumn;
import ch.nolix.systemapi.objectdata.model.ITable;

/**
 * @author Silvan Wyss
 */
public final class Column implements IColumn {
  private static final String DATA_TYPE_CLASS_VARIABLE = "data type class";

  private final Table<Entity> parentTable;

  private final String id;

  private final String name;

  private final FieldType fieldType;

  private final Class<?> dataTypeClass;

  private final ImmutableList<? extends ITable<Entity>> referenceableTables;

  private final ImmutableList<? extends IColumn> backReferenceableColumns;

  /**
   * Creates a new {@link Column} with the given parentTable, id, name, fieldType,
   * dataTypeClass, referenceableTables and backReferenceableColumns.
   * 
   * @param parentTable
   * @param id
   * @param name
   * @param fieldType
   * @param dataTypeClass
   * @param referenceableTables
   * @param backReferenceableColumns
   */
  private Column(
    final Table<Entity> parentTable,
    final String id, final String name,
    final FieldType fieldType,
    final Class<?> dataTypeClass,
    final ExtendedIterable<? extends ITable<Entity>> referenceableTables,
    final ExtendedIterable<? extends IColumn> backReferenceableColumns) {
    Validator.assertThat(id).thatIsNamed(LowerCaseVariableNameCatalog.ID).isNotBlank();
    Validator.assertThat(name).thatIsNamed(LowerCaseVariableNameCatalog.NAME).isNotBlank();
    Validator.assertThat(fieldType).thatIsNamed(FieldType.class).isNotNull();
    Validator.assertThat(dataTypeClass).thatIsNamed(DATA_TYPE_CLASS_VARIABLE).isNotNull();

    this.parentTable = parentTable;
    this.id = id;
    this.name = name;
    this.fieldType = fieldType;
    this.dataTypeClass = dataTypeClass;
    this.referenceableTables = ImmutableList.fromIterable(referenceableTables);
    this.backReferenceableColumns = ImmutableList.fromIterable(backReferenceableColumns);
  }

  /**
   * @param parentTable
   * @param id
   * @param name
   * @param fieldType
   * @param dataTypeClass
   * @param referenceableTables
   * @param backReferenceableColumns
   * @return a new {@link Column} with the given parentTable, id, name, fieldType,
   *         dataTypeClass, referenceableTables and backReferenceableColumns
   * @throws RuntimeException if the given id is null or blank
   * @throws RuntimeException if the given name is null or blank
   * @throws RuntimeException if the given fieldType is null
   * @throws RuntimeException if the given dataTypeClass is null
   */
  public static Column //
  withParentTableAndIdAndNameAndFieldTypeAndDataTypeClassAndReferenceableTablesAndBackReferenceableColumns(
    final Table<Entity> parentTable,
    final String id,
    final String name,
    final FieldType fieldType,
    final Class<?> dataTypeClass,
    final ExtendedIterable<? extends ITable<Entity>> referenceableTables,
    final ExtendedIterable<? extends IColumn> backReferenceableColumns) {
    return new Column(parentTable, id, name, fieldType, dataTypeClass, referenceableTables, backReferenceableColumns);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsValueInPersistedData(final String value) {
    final var midDataAdapterAndSchemaReader = parentTable.getStoredMidDataDataAdapterAndSchemaReader();
    final var tableName = parentTable.getName();
    final var columnName = getName();

    return midDataAdapterAndSchemaReader.tableContainsEntityWithValueAtColumn(tableName, columnName, value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsValueInPersistedDataIgnoringEntities(
    final String value,
    final ExtendedIterable<String> entitiesToIgnoreIds) {
    final var midDataAdapterAndSchemaReader = parentTable.getStoredMidDataDataAdapterAndSchemaReader();
    final var tableName = parentTable.getName();
    final var columnName = getName();

    return //
    midDataAdapterAndSchemaReader.tableContainsEntityWithValueAtColumnIgnoringEntities(
      tableName,
      columnName,
      value,
      entitiesToIgnoreIds);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Class<?> getDataTypeClass() {
    return dataTypeClass;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FieldType getFieldType() {
    return fieldType;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getId() {
    return id;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getName() {
    return name;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DatabaseObjectState getState() {
    if (getStoredParentTable().isClosed()) {
      return DatabaseObjectState.CLOSED;
    }
    return DatabaseObjectState.UNEDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<? extends IColumn> getStoredBackReferenceableColumns() {
    return backReferenceableColumns;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITable<Entity> getStoredParentTable() {
    return parentTable;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<? extends ITable<Entity>> getStoredReferenceableTables() {
    return referenceableTables;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isClosed() {
    return getStoredParentTable().isClosed();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return getStoredParentTable().isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isDeleted() {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEdited() {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isLoaded() {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isNew() {
    return false;
  }
}
