/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndSqlDatabaseEngineCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.sql.sqlproperty.SqlDatabaseEngine;

/**
 * @author Silvan Wyss
 */
final class AndSqlDatabaseEngineCaptorTest {
  @Test
  void testCase_andSqlDatabaseEngine_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new AndSqlDatabaseEngineCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andSqlDatabaseEngine(SqlDatabaseEngine.MS_SQL))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andSqlDatabaseEngine_whenHasSuccessor() {
    // define test parameters
    final var sqlDatabaseEngine = SqlDatabaseEngine.MS_SQL;

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndSqlDatabaseEngineCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andSqlDatabaseEngine(sqlDatabaseEngine);

    // verify
    assertThat(testUnit.getSqlDatabaseEngine()).is(sqlDatabaseEngine);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getSqlDatabaseEngine_whenDoesNotHaveSqlDatabaseEngine() {
    // setup
    final var testUnit = new AndSqlDatabaseEngineCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getSqlDatabaseEngine).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
