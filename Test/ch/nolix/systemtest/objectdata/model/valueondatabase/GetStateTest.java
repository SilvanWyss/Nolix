/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.valueondatabase;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.ValueField;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;

/**
 * @author Silvan Wyss
 */
final class GetStateTest {
  private static final class Pet extends AbstractEntity {
    final ValueField<String> name = ValueField.withValueType(String.class);

    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_getState_whenIsClosed() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    garfield.name.setValue("Garfield");
    nodeDataAdapter.insertEntity(garfield);
    nodeDataAdapter.saveChanges();

    // setup verification
    assertThat(garfield.getState()).is(DatabaseObjectState.CLOSED);

    // execute
    final var result = garfield.name.getState();

    // verify
    assertThat(result).is(DatabaseObjectState.CLOSED);
  }

  @Test
  void testCase_getState_whenIsLoaded() {
    // setup step 1
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    garfield.name.setValue("Garfield");
    nodeDataAdapter.insertEntity(garfield);
    nodeDataAdapter.saveChanges();

    // setup step 2
    final var loadedGarfield = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());

    // setup verification
    assertThat(loadedGarfield.getState()).is(DatabaseObjectState.UNEDITED);

    // execute
    final var result = loadedGarfield.name.getState();

    // verify
    assertThat(result).is(DatabaseObjectState.UNEDITED);
  }

  @Test
  void testCase_getState_whenIsNewAndEdited() {
    // setup
    final var garfield = new Pet();
    garfield.name.setValue("Garfield");

    // setup verification
    assertThat(garfield.getState()).is(DatabaseObjectState.NEW);

    // execute
    final var result = garfield.name.getState();

    // verify
    assertThat(result).is(DatabaseObjectState.NEW);
  }

  @Test
  void testCase_getState_whenIsNewAndNotEdited() {
    // setup
    final var garfield = new Pet();

    // setup verification
    assertThat(garfield.getState()).is(DatabaseObjectState.NEW);

    // execute
    final var result = garfield.name.getState();

    // verify
    assertThat(result).is(DatabaseObjectState.NEW);
  }
}
