/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlmiddata.adapter;

import ch.nolix.baseapi.sql.connection.ISqlConnection;
import ch.nolix.system.sqlmidschema.adapter.SqlSchemaAdapter;

/**
 * @author Silvan Wyss
 */
public final class MsSqlDataAdapter extends AbstractSqlDataAdapter {
  /**
   * Creates a new {@link MsSqlDataAdapter} with the given databaseName and
   * sqlConnection.
   * 
   * @param databaseName
   * @param sqlConnection
   */
  private MsSqlDataAdapter(final String databaseName, final ISqlConnection sqlConnection) {
    super(
      databaseName,
      sqlConnection,
      SqlSchemaAdapter.forDatabaseNameAndSqlConnection(databaseName, sqlConnection));
  }

  /**
   * @param databaseName
   * @param sqlConnection
   * @return a new {@link MsSqlDataAdapter} for the database with the given
   *         databaseName using the given sqlConnection
   */
  public static MsSqlDataAdapter forDatabaseNameAndSqlConnection(
    final String databaseName,
    final ISqlConnection sqlConnection) {
    return new MsSqlDataAdapter(databaseName, sqlConnection);
  }
}
