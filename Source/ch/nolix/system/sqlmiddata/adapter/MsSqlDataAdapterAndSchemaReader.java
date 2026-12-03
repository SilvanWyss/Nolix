/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlmiddata.adapter;

import ch.nolix.baseapi.sql.connection.ISqlConnection;
import ch.nolix.system.middata.adapter.AbstractDataAdapterAndSchemaReader;
import ch.nolix.system.sqlmidschema.adapter.SqlSchemaAdapter;
import ch.nolix.systemapi.middata.adapter.DataAdapterAndSchemaReader;

/**
 * @author Silvan Wyss
 */
public final class MsSqlDataAdapterAndSchemaReader extends AbstractDataAdapterAndSchemaReader {
  private final ISqlConnection sqlConnection;

  /**
   * Creates a new {@link MsSqlDataAdapterAndSchemaReader} with the given
   * databaseName and sqlConnection.
   * 
   * @param databaseName
   * @param sqlConnection
   */
  private MsSqlDataAdapterAndSchemaReader(
    final String databaseName,
    final ISqlConnection sqlConnection) {
    super(
      MsSqlDataAdapter.forDatabaseNameAndSqlConnection(databaseName, sqlConnection),
      SqlSchemaAdapter.forDatabaseNameAndSqlConnection(databaseName, sqlConnection));

    this.sqlConnection = sqlConnection;
  }

  /**
   * @param databaseName
   * @param sqlConnection
   * @return a new {@link MsSqlDataAdapterAndSchemaReader} for the database with
   *         the given databaseName using the given sqlConnection
   */
  public static MsSqlDataAdapterAndSchemaReader forDatabaseNameAndSqlConnection(
    final String databaseName,
    final ISqlConnection sqlConnection) {
    return new MsSqlDataAdapterAndSchemaReader(databaseName, sqlConnection);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DataAdapterAndSchemaReader createEmptyCopy() {
    return forDatabaseNameAndSqlConnection(getDatabaseName(), sqlConnection);
  }
}
