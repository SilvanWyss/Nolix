/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.toargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.toargumentcaptor.ToDatabaseCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ToDatabaseNameCaptorTest {
  @Test
  void testCase_getDatabaseName_whenDoesNotHaveDatabaseName() {
    // setup
    final var testUnit = new ToDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getDatabase).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_toDatabase_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ToDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.toDatabase("my_database"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_toDatabaseName_whenHasSuccessor() {
    // define test parameters
    final var databaseName = "my_database";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ToDatabaseCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.toDatabase(databaseName);

    // verify
    assertThat(testUnit.getDatabase()).isEqualTo(databaseName);
    assertThat(result).is(andNameCaptor);
  }
}
