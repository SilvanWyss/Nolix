/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.model;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.foundation.util.IdCreator;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotBelongToParentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.objectschema.modelmutationvalidator.TableMutationValidator;
import ch.nolix.system.objectschema.modelvalidator.TableValidator;
import ch.nolix.systemapi.database.databaseproperty.DataType;
import ch.nolix.systemapi.midschema.adapter.SchemaAdapter;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.objectschema.model.IColumn;
import ch.nolix.systemapi.objectschema.model.ITable;

/**
 * @author Silvan Wyss
 */
public final class Table extends AbstractSchemaObject implements ITable {
  private static final TableMutationValidator MUTATION_VALIDATOR = new TableMutationValidator();

  private static final TableValidator TABLE_VALIDATOR = new TableValidator();

  private final String id;

  private String memberName;

  private Database parentDatabase;

  private final ILinkedList<Column> memberColumns = LinkedList.createEmpty();

  /**
   * Creates a new {@link Table} with the given id and name.
   * 
   * @param id
   * @param name
   */
  private Table(final String id, final String name) {
    Validator.assertThat(id).thatIsNamed(LowerCaseVariableNameCatalog.ID).isNotBlank();

    this.id = id;
    setName(name);
  }

  /**
   * @param id
   * @param name
   * @return a new {@link Table} with the given id and name
   */
  public static Table withIdAndName(final String id, final String name) {
    return new Table(id, name);
  }

  /**
   * @param name
   * @return a new {@link Table} with the given name
   */
  public static Table withName(final String name) {
    final var id = IdCreator.createIdOf10HexadecimalCharacters();

    return new Table(id, name);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Table addColumn(final IColumn column) {
    MUTATION_VALIDATOR.assertCanAddColumnToTable(this, column);

    TableEditor.addColumnToTable(this, (Column) column);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITable addColumns(final ExtendedIterable<IColumn> columns) {
    for (final var c : columns) {
      addColumn(c);
    }

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Table addColumnWithNameAndContentModel(
    final String name,
    final FieldType fieldType,
    final DataType dataType,
    final ExtendedIterable<? extends ITable> referenceableTables,
    final ExtendedIterable<? extends IColumn> backReferenceableColumns) {
    final var columnId = IdCreator.createIdOf10HexadecimalCharacters();

    final var column = //
    Column.withIdAndNameAndContentModel(
      columnId,
      name,
      fieldType,
      dataType,
      referenceableTables,
      backReferenceableColumns);

    return addColumn(column);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToDatabase() {
    return parentDatabase != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void delete() {
    MUTATION_VALIDATOR.assertCanDeleteTable(this);

    TableEditor.deleteTable(this);
  }

  //For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public int getColumnCount() {
    return memberColumns.getCount();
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
    return memberName;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<? extends IColumn> getStoredColumns() {
    return memberColumns;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Database getStoredParentDatabase() {
    assertBelongsToDatabase();

    return parentDatabase;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return belongsToDatabase() && getStoredParentDatabase().isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Table setName(final String name) {
    MUTATION_VALIDATOR.assertCanSetNameToTable(this, name);

    TableEditor.setNameToTable(this, name);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteClose() {
    // Does not call getStoredColumns method to avoid that the columns need to be
    // loaded from the database.
    for (final var c : memberColumns) {
      c.close();
    }
  }

  /**
   * Adds the given column to the current {@link Table}.
   * 
   * @param column
   */
  void addColumnAttribute(final Column column) {
    memberColumns.addAtEnd(column);
  }

  /**
   * @return the mid schema adapter of the parent database of the current
   *         {@link Table}
   */
  SchemaAdapter getStoredMidSchemaAdapter() {
    return getStoredParentDatabase().getStoredMidSchemaAdapter();
  }

  /**
   * Removes the given column from the current {@link Table}.
   * 
   * @param column
   */
  void removeColumnAttribute(final Column column) {
    memberColumns.removeStrictlyFirstOccurrenceOf(column);
  }

  /**
   * Sets the given name to the current {@link Table}.
   * 
   * @param name
   */
  void setNameAttribute(final String name) {
    memberName = name;
  }

  /**
   * Sets the given parentDatabase to the current {@link Table}.
   * 
   * @param parentDatabase
   * @throws RuntimeException if the given parentDatabase is null
   * @throws RuntimeException if the current {@link Table} belongs already to a
   *                          database
   */
  void setParentDatabase(final Database parentDatabase) {
    Validator.assertThat(parentDatabase).thatIsNamed("parent database").isNotNull();
    TABLE_VALIDATOR.assertDoesNotBelongToDatabase(this);

    this.parentDatabase = parentDatabase;
  }

  /**
   * @throws RuntimeException if the current {@link Table} does not belong to a
   *                          database
   */
  private void assertBelongsToDatabase() {
    if (!belongsToDatabase()) {
      throw ArgumentDoesNotBelongToParentException.forArgumentAndParentType(this, Database.class);
    }
  }
}
