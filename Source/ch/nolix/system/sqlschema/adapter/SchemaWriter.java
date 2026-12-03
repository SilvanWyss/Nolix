/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlschema.adapter;

import ch.nolix.base.datastructure.arraylist.ArrayList;
import ch.nolix.base.resourcecontrol.closecontroller.CloseController;
import ch.nolix.base.resourcecontrol.resourcevalidator.ResourceValidator;
import ch.nolix.base.sql.sqltool.SqlCollector;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.IArrayList;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.resourcecontrol.closecontroller.ICloseController;
import ch.nolix.baseapi.sql.connection.ISqlConnection;
import ch.nolix.system.sqlschema.statementcreator.StatementCreator;
import ch.nolix.systemapi.midschema.structure.TableIdentification;
import ch.nolix.systemapi.sqlschema.adapter.ISchemaWriter;
import ch.nolix.systemapi.sqlschema.model.ColumnDto;
import ch.nolix.systemapi.sqlschema.model.TableDto;

/**
 * @author Silvan Wyss
 */
public final class SchemaWriter implements ISchemaWriter {
  private static final StatementCreator STATEMENT_CREATOR = new StatementCreator();

  private final ICloseController closeController = CloseController.forElement(this);

  private final ISqlConnection sqlConnection;

  private final SqlCollector sqlCollector = new SqlCollector();

  private final IArrayList<String> memberAdditionalSqlStatements = ArrayList.createEmpty();

  private int saveCount;

  /**
   * Creates a new {@link SchemaWriter} with the given databaseName and
   * sqlConnection.
   * 
   * @param databaseName
   * @param sqlConnection
   */
  private SchemaWriter(final String databaseName, final ISqlConnection sqlConnection) {
    Validator.assertThat(databaseName).thatIsNamed(LowerCaseVariableNameCatalog.DATABASE_NAME).isNotBlank();
    ResourceValidator.assertIsOpen(sqlConnection);

    this.sqlConnection = sqlConnection;
    createCloseDependencyTo(sqlConnection);

    sqlCollector.addSqlStatement("USE " + databaseName);
  }

  /**
   * @param databaseName
   * @param sqlConnection
   * @return a new {@link SchemaWriter} for the database with the given
   *         databaseName using the given sqlConnection
   */
  public static SchemaWriter forDatabaseNameAndSqlConnection(
    final String databaseName,
    final ISqlConnection sqlConnection) {
    return new SchemaWriter(databaseName, sqlConnection);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addAdditionalSqlStatements(final ExtendedIterable<String> additionalSqlStatements) {
    memberAdditionalSqlStatements.addAtEnd(additionalSqlStatements);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addColumn(final TableIdentification table, final ColumnDto column) {
    final var tableName = table.tableName();
    final var statement = STATEMENT_CREATOR.createStatementToAddColumn(tableName, column);

    sqlCollector.addSqlStatement(statement);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addColumns(final TableIdentification table, final ExtendedIterable<ColumnDto> columns) {
    for (final var c : columns) {
      addColumn(table, c);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addTable(final TableDto table) {
    final var statement = STATEMENT_CREATOR.createStatementToAddTable(table);

    sqlCollector.addSqlStatement(statement);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addTables(final ExtendedIterable<TableDto> tables) {
    for (final var t : tables) {
      addTable(t);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addTables(final TableDto... tables) {
    for (final var t : tables) {
      addTable(t);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void deleteColumn(final String tableName, final String columnName) {
    final var statement = STATEMENT_CREATOR.createStatementToDeleteColumn(tableName, columnName);

    sqlCollector.addSqlStatement(statement);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void deleteColumnIfExists(final String tableName, final String columnName) {
    final var statement = STATEMENT_CREATOR.createStatementToDeleteColumnIfExists(tableName, columnName);

    sqlCollector.addSqlStatement(statement);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void deleteTable(final String tableName) {
    final var statement = STATEMENT_CREATOR.createStatementToDeleteTable(tableName);

    sqlCollector.addSqlStatement(statement);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getSaveCount() {
    return saveCount;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ICloseController getStoredCloseController() {
    return closeController;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasChanges() {
    return sqlCollector.containsAny();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void noteClose() {
    // Does nothing.
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void renameColumn(final String tableName, final String columnName, final String newColumnName) {
    final var statement = STATEMENT_CREATOR.createStatementToRenameColumn(tableName, columnName, newColumnName);

    sqlCollector.addSqlStatement(statement);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void renameColumnIfExists(final String tableName, final String columnName, final String newColumnName) {
    final var statement = STATEMENT_CREATOR.createStatementToRenameColumnIfExists(tableName, columnName, newColumnName);

    sqlCollector.addSqlStatement(statement);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void renameTable(final String tableName, final String newTableName) {
    final var statement = STATEMENT_CREATOR.createStatementToRenameTable(tableName, newTableName);

    sqlCollector.addSqlStatement(statement);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void reset() {
    sqlCollector.clear();
    memberAdditionalSqlStatements.clear();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void saveChanges() {
    try {
      sqlCollector.addSqlStatements(memberAdditionalSqlStatements);
      sqlCollector.executeAndClearUsingConnection(sqlConnection);
      saveCount++;
    } finally {
      reset();
    }
  }
}
