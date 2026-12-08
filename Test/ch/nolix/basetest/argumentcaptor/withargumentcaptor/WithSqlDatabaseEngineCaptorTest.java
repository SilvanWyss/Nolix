/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.withargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.withargumentcaptor.WithSqlDatabaseEngineCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.sql.sqlproperty.SqlDatabaseEngine;

/**
 * @author Silvan Wyss
 */
final class WithSqlDatabaseEngineCaptorTest {
  @Test
  void testCase_getSqlDatabaseEngine_whenDoesNotHaveSqlDatabaseEngine() {
    // setup
    final var testUnit = new WithSqlDatabaseEngineCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getSqlDatabaseEngine).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withSqlDatabaseEngine_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new WithSqlDatabaseEngineCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.withSqlDatabaseEngine(SqlDatabaseEngine.MS_SQL))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withSqlDatabaseEngine_whenHasSuccessor() {
    // define test parameters
    final var sqlDatabaseEngine = SqlDatabaseEngine.MS_SQL;

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new WithSqlDatabaseEngineCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.withSqlDatabaseEngine(sqlDatabaseEngine);

    // verify
    assertThat(testUnit.getSqlDatabaseEngine()).isEqualTo(sqlDatabaseEngine);
    assertThat(result).is(andNameCaptor);
  }
}
