/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.adapter;

import ch.nolix.baseapi.net.netcatalog.PortCatalog;
import ch.nolix.baseapi.sql.connection.ISqlConnection;

/**
 * @author Silvan Wyss
 */
public final class MsSqlSchemaAdapter extends AbstractSchemaAdapter {
  public static final int DEFAULT_PORT = PortCatalog.MS_SQL;

  /**
   * Creates a new {@link MsSqlSchemaAdapter} with the given databaseName and
   * msSqlSchemaAdapter.
   * 
   * @param databaseName
   * @param msSqlSchemaAdapter
   */
  private MsSqlSchemaAdapter(
    String databaseName,
    final ch.nolix.system.sqlmidschema.adapter.SqlSchemaAdapter msSqlSchemaAdapter) {
    super(databaseName, msSqlSchemaAdapter);
  }

  /**
   * @param databaseName
   * @param sqlConnection
   * @return a new {@link MsSqlSchemaAdapter} for the database with the given
   *         databaseName using the given sqlConnection
   */
  public static MsSqlSchemaAdapter forDatabaseNameAndSqlConnection(
    final String databaseName,
    final ISqlConnection sqlConnection) {
    return //
    new MsSqlSchemaAdapter(
      databaseName,
      ch.nolix.system.sqlmidschema.adapter.SqlSchemaAdapter.forDatabaseNameAndSqlConnection(
        databaseName,
        sqlConnection));
  }
}
