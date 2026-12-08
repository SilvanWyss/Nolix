/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.fieldexaminer;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.fieldexaminer.ValueFieldExaminer;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.ValueField;

/**
 * @author Silvan Wyss
 */
final class ValueFieldExaminerTest {
  private static final class Pet extends AbstractEntity {
    private final ValueField<String> name = ValueField.withValueType(String.class);

    public Pet() {
      initialize();
    }
  }

  @Test
  void testCase_canSetValue() {
    // setup
    final var pet = new Pet();
    final String valueToSet = "Garfield";
    final var testUnit = new ValueFieldExaminer();

    // execute
    final var result = testUnit.canSetValue(pet.name, valueToSet);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_canSetValue_whenGivenValueIsClosed() {
    // setup
    final var pet = new Pet();
    try ( //
    final var databaseAdapter = //
    NodeDataAdapter
      .forTemporaryInMemoryDatabase()
      .withName("my_database")
      .andSchema(EntityTypeSet.withEntityType(Pet.class))) {
      databaseAdapter.insertEntity(pet);
    }
    final String valueToSet = "Garfield";
    final var testUnit = new ValueFieldExaminer();

    // setup verification
    assertThat(pet.name.isClosed()).isTrue();

    // execute
    final var result = testUnit.canSetValue(pet.name, valueToSet);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_canSetValue_whenGivenValueToSetIsNull() {
    // setup
    final var pet = new Pet();
    final String valueToSet = null;
    final var testUnit = new ValueFieldExaminer();

    // execute
    final var result = testUnit.canSetValue(pet.name, valueToSet);

    // verify
    assertThat(result).isFalse();
  }
}
