/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor.andsqldatabaseenginecaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndSqlDatabaseEngineCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AndSqlDatabaseEngineCaptorTest {
  @Test
  void testCase_getSqlDatabaseEngine_whenDoesNotHaveSqlDatabaseEngine() {
    // setup
    final var testUnit = new AndSqlDatabaseEngineCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getSqlDatabaseEngine).throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
