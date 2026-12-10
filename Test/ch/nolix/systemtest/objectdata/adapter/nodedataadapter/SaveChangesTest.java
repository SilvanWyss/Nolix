/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.adapter.nodedataadapter;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.document.node.MutableNode;
import ch.nolix.baseapi.errorcontrol.generalexception.ChangedResourceException;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectschema.adapter.NodeSchemaAdapter;
import ch.nolix.system.objectschema.model.Column;
import ch.nolix.systemapi.database.databaseproperty.DataType;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;

/**
 * @author Silvan Wyss
 */
final class SaveChangesTest {
  private static final class Pet extends AbstractEntity {
    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_saveChanges_whenDoesNotHaveChanges() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var testUnit = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);

    // execute
    testUnit.saveChanges();

    // verify
    assertThat(testUnit.getSaveCount()).isEqualTo(1);
    assertThat(testUnit.isChangeFree()).isTrue();
  }

  @Test
  void testCase_saveChanges_whenHasChanges() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var testUnit = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    testUnit.insertEntity(new Pet());

    // execute
    testUnit.saveChanges();

    // verify
    assertThat(testUnit.getSaveCount()).isEqualTo(1);
    assertThat(testUnit.isChangeFree()).isTrue();
  }

  @Test
  void testCase_saveChanges_whenHasChangesAndSchemaWasChangedInTheMeanwhile() {
    // setup step 1: create a database
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    NodeDataAdapter
      .forNodeDatabase(nodeDatabase)
      .withName("my_database")
      .andSchema(schema)
      .saveChanges();

    // setup step 2: Prepare changes for the database.
    final var testUnit = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    testUnit.insertEntity(new Pet());

    // setup step 4: Edit the schema of the database.
    final var schemaAdapter = NodeSchemaAdapter.forNodeDatabase("MyDatabase", nodeDatabase);
    schemaAdapter
      .getStoredTableByName("Pet")
      .addColumn(
        Column.withIdAndNameAndContentModel(
          "id",
          "name",
          FieldType.VALUE_FIELD, DataType.STRING,
          ImmutableList.createEmpty(),
          ImmutableList.createEmpty()));
    schemaAdapter.saveChanges();

    // execute & verify: Try to save the the changes to the database.
    assertThatRunning(testUnit::saveChanges)
      .throwsException()
      .ofType(ChangedResourceException.class)
      .withMessage("The schema was changed in the meanwhile.");
  }
}
