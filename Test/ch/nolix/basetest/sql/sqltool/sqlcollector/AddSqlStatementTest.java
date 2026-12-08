/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.sql.sqltool.sqlcollector;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.sql.sqltool.SqlCollector;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;

/**
 * @author Silvan Wyss
 */
final class AddSqlStatementTest {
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
}
