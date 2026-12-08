/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndDatabaseCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AndDatabaseCaptorTest {
  @Test
  void testCase_andDatabase_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new AndDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andDatabase("database"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andDatabase_whenHasSuccessor() {
    // define test parameters
    final var database = "database";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndDatabaseCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andDatabase(database);

    // verify
    assertThat(testUnit.getDatabase()).isEqualTo(database);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getDatabase_whenDoesNotHaveADatabase() {
    // setup
    final var testUnit = new AndDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getDatabase).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
