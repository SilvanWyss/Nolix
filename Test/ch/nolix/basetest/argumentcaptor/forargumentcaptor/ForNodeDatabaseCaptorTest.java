/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.forargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForNodeDatabaseCaptor;
import ch.nolix.base.document.node.MutableNode;
import ch.nolix.baseapi.document.node.IMutableNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ForNodeDatabaseCaptorTest {
  @Test
  void testCase_forNodeDatabase_whenDoesNotHaveSuccessor() {
    // setup
    final var database = MutableNode.createEmpty();
    final var testUnit = new ForNodeDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.forNodeDatabase(database))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_forNodeDatabase_whenHasSuccessor() {
    // setup
    final var database = MutableNode.createEmpty();
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForNodeDatabaseCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forNodeDatabase(database);

    // verify
    assertThat(testUnit.getStoredNodeDatabase()).isEqualTo(database);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_forTemporaryInMemoryNodeDatabase_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ForNodeDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::forTemporaryInMemoryNodeDatabase)
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_forTemporaryInMemoryNodeDatabase_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForNodeDatabaseCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forTemporaryInMemoryNodeDatabase();

    // verify
    assertThat(testUnit.getStoredNodeDatabase()).isOfType(IMutableNode.class);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getStoredNodeDatabase_whenDoesNotHaveNodeDatabase() {
    // setup
    final var testUnit = new ForNodeDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getStoredNodeDatabase)
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
