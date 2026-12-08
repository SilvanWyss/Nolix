/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.sql.sqltool.sqlcollector;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.sql.sqltool.SqlCollector;
import ch.nolix.baseapi.sql.connection.ISqlConnection;

/**
 * @author Silvan Wyss
 */
final class SqlCollectorTest {
  @Test
  void testCase_addSqlStatements() {
    // setup
    final var sqlStatement1 = "CREATE TABLE Person (Name nvarchar(100),WeightInKilogram Float);";
    final var sqlStatement2 = "CREATE TABLE Pet (Name nvarchar(100),WeightInKilogram Float);";
    final var sqlStatements = ImmutableList.withElements(sqlStatement1, sqlStatement2);
    final var testUnit = new SqlCollector();

    // execute
    testUnit.addSqlStatements(sqlStatements);

    // verify
    final var actualSqlStatements = testUnit.getSqlStatements();
    assertThat(actualSqlStatements).containsExactlyInSameOrder(sqlStatement1, sqlStatement2);
  }

  @Test
  void testCase_constructor() {
    // execute
    final var result = new SqlCollector();

    // verify
    assertThat(result.isEmpty()).isTrue();
    assertThat(result.getSqlStatements()).isEmpty();
  }

  @Test
  void testCase_executeAndClearUsingConnection() {
    // setup
    final var sqlConnectionMock = Mockito.mock(ISqlConnection.class);
    final var testUnit = new SqlCollector();
    testUnit.addSqlStatement("CREATE TABLE Person (Name nvarchar(100),WeightInKilogram Float);");
    testUnit.addSqlStatement("CREATE TABLE Pet (Name nvarchar(100),WeightInKilogram Float);");

    // execute
    testUnit.executeAndClearUsingConnection(sqlConnectionMock);

    // verify
    assertThat(testUnit.isEmpty()).isTrue();
    Mockito.verify(sqlConnectionMock).executeStatements(testUnit.getSqlStatements());
  }
}
