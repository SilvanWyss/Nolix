/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.sql.sqltool;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.sql.sqltool.SqlCollector;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.baseapi.sql.connection.ISqlConnection;

/**
 * @author Silvan Wyss
 */
final class SqlCollectorTest {
  @Test
  void testCase_addSqlStatement() {
    // setup
    final var sqlStatement1 = "CREATE TABLE Person (Name nvarchar(100),WeightInKilogram Float);";
    final var sqlStatement2 = "CREATE TABLE Pet (Name nvarchar(100),WeightInKilogram Float);";
    final var testUnit = new SqlCollector();

    // execute
    testUnit.addSqlStatement(sqlStatement1);
    testUnit.addSqlStatement(sqlStatement2);

    // verify
    final var actualSqlStatements = testUnit.getSqlStatements();
    assertThat(actualSqlStatements).containsExactlyInSameOrder(sqlStatement1, sqlStatement2);
  }

  @ParameterizedTest
  @ValueSource(strings = { StringCatalog.EMPTY_STRING, StringCatalog.SPACE, StringCatalog.TAB })
  void testCase_addSqlStatement_whenGivenSqlStatementIsBlank(final String sqlStatement) {
    // setup
    final var testUnit = new SqlCollector();

    // execute & verify
    assertThatRunning(() -> testUnit.addSqlStatement(sqlStatement))
      .throwsException()
      .ofType(InvalidArgumentException.class)
      .withMessage("The given SQL statement is blank.");
  }

  @Test
  void testCase_addSqlStatement_whenGivenSqlStatementIsNull() {
    // setup
    final String sqlStatement = null;
    final var testUnit = new SqlCollector();

    // execute & verify
    assertThatRunning(() -> testUnit.addSqlStatement(sqlStatement))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given SQL statement is null.");
  }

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
