/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.entity;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;

/**
 * @author Silvan Wyss
 */
final class EntityTest {
  private static final class Thing extends AbstractEntity {
    // This class is a sub class without additional methods.
  }

  @Test
  void testCase_constructor() {
    // execute
    final var result = new Thing();

    // verify part 1: parents
    assertThat(result.belongsToDatabase()).isFalse();
    assertThat(result.belongsToTable()).isFalse();

    // verify part 2: attributes
    assertThat(result.getId()).hasLength(10);
    assertThat(result.getStoredFields()).isEmpty();
    assertThat(result.hasSaveStamp()).isFalse();

    // verify part 3: state
    assertThat(result.getState()).is(DatabaseObjectState.NEW);
    assertThat(result.isNew()).isTrue();
    assertThat(result.isLoaded()).isFalse();
    assertThat(result.isEdited()).isFalse();
    assertThat(result.isDeleted()).isFalse();
    assertThat(result.isOpen()).isTrue();
    assertThat(result.isConnectedWithRealDatabase()).isFalse();
    assertThat(result.isReferencedInPersistedData()).isFalse();
  }

  @Test
  void testCase_getShortDescription() {
    // setup
    final var testUnit = new Thing();

    // execute
    final var result = testUnit.getShortDescription();

    // verify
    assertThat(result).isEqualTo("Thing (id: " + testUnit.getId() + ")");
  }

  @Test
  void testCase_toString() {
    // setup
    final var testUnit = new Thing();

    // execute
    final var result = testUnit.toString();

    // verify
    final var shortDescription = testUnit.getShortDescription();
    assertThat(result).isEqualTo(shortDescription);
  }
}
