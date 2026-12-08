/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.forargumentcaptor.forsqldatabaseenginecaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.forargumentcaptor.ForSqlDatabaseEngineCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ForSqlDatabaseEngineCaptorTest {
  @Test
  void testCase_getSqlDatabaseEngine_whenDoesNotHaveSqlDatabaseEngine() {
    // setup
    final var testUnit = new ForSqlDatabaseEngineCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getSqlDatabaseEngine).throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
