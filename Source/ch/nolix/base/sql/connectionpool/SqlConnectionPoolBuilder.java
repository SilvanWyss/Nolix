/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.sql.connectionpool;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndDatabaseCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndLoginNameCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPasswordCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPortCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForHostCaptor;
import ch.nolix.base.argumentcaptor.withargumentcaptor.WithSqlDatabaseEngineCaptor;

/**
 * @author Silvan Wyss
 */
public final class SqlConnectionPoolBuilder
extends
ForHostCaptor< //
AndPortCaptor< //
AndDatabaseCaptor< //
WithSqlDatabaseEngineCaptor< //
AndLoginNameCaptor< //
AndPasswordCaptor<SqlConnectionPool>>>>>> {
  /**
   * Creates a new {@link SqlConnectionPoolBuilder}.
   */
  private SqlConnectionPoolBuilder() {
    super(
      new AndPortCaptor<>(
        new AndDatabaseCaptor<>(
          new WithSqlDatabaseEngineCaptor<>(
            new AndLoginNameCaptor<>(
              new AndPasswordCaptor<>())))));

    setBuilder(this::buildSqlConnectionPool);
  }

  /**
   * @return a new {@link SqlConnectionPoolBuilder}
   */
  public static SqlConnectionPoolBuilder createConnectionPool() {
    return new SqlConnectionPoolBuilder();
  }

  /**
   * @return a new {@link SqlConnectionPool} with the arguments the current
   *         {@link SqlConnectionPoolBuilder} has captured
   */
  private SqlConnectionPool buildSqlConnectionPool() {
    return //
    SqlConnectionPool.withHostAndPortAndDatabaseNameAndSqlDatabaseEngineAndLoginNameAndLoginPassword(
      getHost(),
      suArCa().getPort(),
      suArCa().suArCa().getDatabase(),
      suArCa().suArCa().suArCa().getSqlDatabaseEngine(),
      suArCa().suArCa().suArCa().suArCa().getLoginName(),
      suArCa().suArCa().suArCa().suArCa().suArCa().getPassword());
  }
}
