/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.database.databaseobjectexaminer;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.system.database.databaseobjectexaminer.DatabaseObjectExaminer;
import ch.nolix.systemapi.database.databaseobject.DatabaseObject;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;

/**
 * @author Silvan Wyss
 */
final class IsNewOrLoadedTest {
  @Test
  void testCase_isNewOrLoaded_whenGivenDatabaseObjectIsClosed() {
    // setup databaseObjectMock
    final var databaseObjectMock = Mockito.mock(DatabaseObject.class);
    Mockito.when(databaseObjectMock.getState()).thenReturn(DatabaseObjectState.CLOSED);

    // setup testUnit
    final var testUnit = new DatabaseObjectExaminer();

    // execute
    final var result = testUnit.isNewOrLoaded(databaseObjectMock);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isNewOrLoaded_whenGivenDatabaseObjectIsDeleted() {
    // setup databaseObjectMock
    final var databaseObjectMock = Mockito.mock(DatabaseObject.class);
    Mockito.when(databaseObjectMock.getState()).thenReturn(DatabaseObjectState.DELETED);

    // setup testUnit
    final var testUnit = new DatabaseObjectExaminer();

    // execute
    final var result = testUnit.isNewOrLoaded(databaseObjectMock);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isNewOrLoaded_whenGivenDatabaseObjectIsEdited() {
    // setup databaseObjectMock
    final var databaseObjectMock = Mockito.mock(DatabaseObject.class);
    Mockito.when(databaseObjectMock.getState()).thenReturn(DatabaseObjectState.EDITED);

    // setup testUnit
    final var testUnit = new DatabaseObjectExaminer();

    // execute
    final var result = testUnit.isNewOrLoaded(databaseObjectMock);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isNewOrLoaded_whenGivenDatabaseObjectIsLoaded() {
    // setup databaseObjectMock
    final var databaseObjectMock = Mockito.mock(DatabaseObject.class);
    Mockito.when(databaseObjectMock.getState()).thenReturn(DatabaseObjectState.UNEDITED);

    // setup testUnit
    final var testUnit = new DatabaseObjectExaminer();

    // execute
    final var result = testUnit.isNewOrLoaded(databaseObjectMock);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_isNewOrLoaded_whenGivenDatabaseObjectIsNew() {
    // setup databaseObjectMock
    final var databaseObjectMock = Mockito.mock(DatabaseObject.class);
    Mockito.when(databaseObjectMock.getState()).thenReturn(DatabaseObjectState.NEW);

    // setup testUnit
    final var testUnit = new DatabaseObjectExaminer();

    // execute
    final var result = testUnit.isNewOrLoaded(databaseObjectMock);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_isNewOrLoaded_whenGivenDatabaseObjectIsNull() {
    // setup
    final var testUnit = new DatabaseObjectExaminer();

    // execute
    final var result = testUnit.isNewOrLoaded(null);

    // verify
    assertThat(result).isFalse();
  }
}
