/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.model;

import ch.nolix.base.datastructure.arraylist.ArrayList;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.IArrayList;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.objectschema.modelexaminer.ColumnExaminer;
import ch.nolix.system.objectschema.modelvalidator.ColumnValidator;
import ch.nolix.systemapi.database.databaseproperty.DataType;
import ch.nolix.systemapi.midschema.adapter.SchemaAdapter;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.midschema.structure.ColumnIdentification;
import ch.nolix.systemapi.midschema.structure.TableIdentification;
import ch.nolix.systemapi.objectschema.model.IColumn;
import ch.nolix.systemapi.objectschema.model.IDatabase;
import ch.nolix.systemapi.objectschema.model.ITable;

/**
 * @author Silvan Wyss
 */
public final class Column extends AbstractSchemaObject implements IColumn {
  private static final String INITIAL_HEADER = StringCatalog.PASCAL_CASE_DEFAULT;

  private static final ColumnValidator COLUMN_VALIDATOR = new ColumnValidator();

  private static final ColumnExaminer COLUMN_EXAMINER = new ColumnExaminer();

  private static final ColumnEditor COLUMN_EDITOR = new ColumnEditor();

  private final String id;

  private Table parentTable;

  private String name = INITIAL_HEADER;

  private FieldType fieldType = FieldType.VALUE_FIELD;

  private DataType dataType = DataType.STRING;

  private final IArrayList<ITable> referenceableTables = ArrayList.createEmpty();

  private final IArrayList<IColumn> backReferenceableColumns = ArrayList.createEmpty();

  /**
   * Creates a new {@link Column} with the given id, name, fieldType, dataType,
   * referenceableTables and backReferenceableColumns.
   * 
   * @param id
   * @param name
   * @param fieldType
   * @param dataType
   * @param referenceableTables
   * @param backReferenceableColumns
   */
  private Column(
    final String id,
    final String name,
    final FieldType fieldType,
    final DataType dataType,
    final ExtendedIterable<? extends ITable> referenceableTables,
    final ExtendedIterable<? extends IColumn> backReferenceableColumns) {
    Validator.assertThat(id).thatIsNamed(LowerCaseVariableNameCatalog.ID).isNotBlank();

    this.id = id;
    setName(name);
    this.referenceableTables.addAtEnd(referenceableTables);

    setContentModel(fieldType, dataType, referenceableTables, backReferenceableColumns);
  }

  /**
   * @param id
   * @param name
   * @param fieldType
   * @param dataType
   * @param referenceableTables
   * @param backReferenceableColumns
   * @return a new {@link Column} with the given id, name and the given fieldType,
   *         dataType, referenceableTables and backReferenceableColumns as content
   *         model
   */
  public static Column withIdAndNameAndContentModel(
    final String id,
    final String name,
    final FieldType fieldType,
    final DataType dataType,
    final ExtendedIterable<? extends ITable> referenceableTables,
    final ExtendedIterable<? extends IColumn> backReferenceableColumns) {
    return new Column(id, name, fieldType, dataType, referenceableTables, backReferenceableColumns);
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToDatabase() {
    return //
    parentTable != null
    && parentTable.belongsToDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToTable() {
    return parentTable != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void delete() {
    COLUMN_EDITOR.deleteColumn(this);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DataType getDataType() {
    return dataType;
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
  public ExtendedIterable<? extends IColumn> getStoredBackReferenceableColumns() {
    return backReferenceableColumns;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IDatabase getStoredParentDatabase() {
    return getStoredParentTable().getStoredParentDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Table getStoredParentTable() {
    COLUMN_VALIDATOR.assertBelongsToTable(this);

    return parentTable;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<? extends ITable> getStoredReferenceableTables() {
    return referenceableTables;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isBackReferenced() {
    if (!COLUMN_EXAMINER.isBaseReferenceColumn(this)) {
      return false;
    }

    return isBackReferencedWhenIsAnyReferenceColumn();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return belongsToTable() && getStoredParentTable().isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return //
    isNew()
    || getStoredMidSchemaAdapter().columnIsEmpty(getStoredParentTable().getName(), getName());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesBackColumn(final IColumn column) {
    return getStoredBackReferenceableColumns().contains(column);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesTable(final ITable table) {
    return referenceableTables.contains(table);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Column setContentModel(
    final FieldType fieldType,
    final DataType dataType,
    final ExtendedIterable<? extends ITable> referenceableTables,
    final ExtendedIterable<? extends IColumn> backReferenceableColumns) {
    COLUMN_EDITOR.setContentModelToColumn(this, fieldType, dataType, referenceableTables, backReferenceableColumns);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Column setName(final String name) {
    COLUMN_EDITOR.setNameToColumn(this, name);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteClose() {
    // Does nothing.
  }

  /**
   * @return the columns that reference back the current {@link Column}
   */
  ExtendedIterable<? extends IColumn> getStoredBackReferencingColumns() {
    if (!COLUMN_EXAMINER.isBaseReferenceColumn(this)) {
      return LinkedList.createEmpty();
    }

    return getStoredBackReferencingColumnsWhenIsReferenceColumn();
  }

  /**
   * @return the mid schema adapter of the parent database of the current
   *         {@link Column}
   */
  SchemaAdapter getStoredMidSchemaAdapter() {
    return ((Database) getStoredParentDatabase()).getStoredMidSchemaAdapter();
  }

  /**
   * Sets the given content model attributes to the current {@link Column}.
   * 
   * @param fieldType
   * @param dataType
   * @param referenceableTables
   * @param backReferenceableColumns
   * @throws RuntimeException if the current {@link Column} cannot set the given
   *                          content model attributes
   */
  void setContentModelAttribute(
    final FieldType fieldType,
    final DataType dataType,
    final ExtendedIterable<? extends ITable> referenceableTables,
    final ExtendedIterable<? extends IColumn> backReferenceableColumns) {
    COLUMN_VALIDATOR.assertCanSetContentModel(this, fieldType, dataType, referenceableTables, backReferenceableColumns);

    this.referenceableTables.clear();
    this.backReferenceableColumns.clear();

    this.fieldType = fieldType;
    this.dataType = dataType;
    this.referenceableTables.addAtEnd(referenceableTables);
    this.backReferenceableColumns.addAtEnd(backReferenceableColumns);
  }

  /**
   * Sets the content model of the current {@link Column} to the database.
   */
  void setContentModelToDatabase() {
    final var table = getStoredParentTable();
    final var tableId = table.getId();
    final var tableName = table.getName();
    final var tableIdentification = new TableIdentification(tableId, tableName);
    final var columnId = getId();
    final var columnName = getName();
    final var columnIdentification = new ColumnIdentification(columnId, columnName);
    final var localFieldType = getFieldType();
    final var localDataType = getDataType();
    final var referenceableTableIdsView = getStoredReferenceableTables().getViewOf(ITable::getId);
    final var backReferenceableColumnIdsView = getStoredBackReferenceableColumns().getViewOf(IColumn::getId);

    getStoredMidSchemaAdapter().setColumnModel(
      tableIdentification,
      columnIdentification,
      localFieldType,
      localDataType,
      referenceableTableIdsView,
      backReferenceableColumnIdsView);
  }

  /**
   * Sets the given header as name to the current {@link Column}.
   * 
   * @param header
   */
  void setNameAttribute(final String header) {
    this.name = header;
  }

  /**
   * Sets the given parentTable to the current {@link Column}.
   * 
   * @param parentTable
   */
  void setParentTableAttribute(final Table parentTable) {
    this.parentTable = parentTable;
  }

  /**
   * @return the columns that reference back the current {@link Column} for the
   *         case that the current {@link Column} is a reference column
   */
  private ExtendedIterable<? extends IColumn> getStoredBackReferencingColumnsWhenIsReferenceColumn() {
    if (belongsToDatabase()) {
      return //
      getStoredParentDatabase()
        .getStoredTables()
        .toMultiples(t -> t.getStoredColumns().getStoredSelected(c -> c.referencesBackColumn(this)));
    }

    if (belongsToTable()) {
      return getStoredParentTable().getStoredColumns().getStoredSelected(c -> c.referencesBackColumn(this));
    }

    return LinkedList.createEmpty();
  }

  /**
   * @return true if the current {@link Column} is back referenced for the case
   *         that it is any reference column, false otherwise
   */
  private boolean isBackReferencedWhenIsAnyReferenceColumn() {
    if (belongsToDatabase()) {
      return //
      getStoredParentDatabase()
        .getStoredTables()
        .containsMatching(
          t -> t.getStoredColumns().containsMatching(c -> c.referencesBackColumn(this)));
    }

    if (belongsToTable()) {
      return getStoredParentTable().getStoredColumns().containsMatching(c -> c.referencesBackColumn(this));
    }

    return false;
  }
}
