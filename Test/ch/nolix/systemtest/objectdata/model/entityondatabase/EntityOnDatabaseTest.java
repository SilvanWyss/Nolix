/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.entityondatabase;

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
final class EntityOnDatabaseTest {
  private static final class Pet extends AbstractEntity {
    final ValueField<Integer> ageInYears = ValueField.withValueType(Integer.class);

    Pet() {
      initialize();
    }

    void setInsertAction_(final Runnable insertAction) {
      setInsertAction(insertAction);
    }
  }

  @Test
  void testCase_isInserted_whenHasInsertAction() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var testUnit = new Pet();
    testUnit.ageInYears.setValue(0);
    testUnit.setInsertAction_(() -> testUnit.ageInYears.setValue(1));

    // setup verification
    assertThat(testUnit.ageInYears.getStoredValue()).isEqualTo(0);

    // execute
    nodeDataAdapter.insertEntity(testUnit);

    // verify
    assertThat(testUnit.ageInYears.getStoredValue()).isEqualTo(1);
  }

  @Test
  void testCase_isLoaded() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var garfield = new Pet();
    garfield.ageInYears.setValue(5);
    nodeDataAdapter.insertEntity(garfield);
    nodeDataAdapter.saveChanges();

    // execute
    final var loadedGarfield = //
    nodeDataAdapter.getStoredTableByEntityType(Pet.class).getStoredEntityById(garfield.getId());

    // verify
    assertThat(loadedGarfield.getState()).is(DatabaseObjectState.UNEDITED);
    assertThat(loadedGarfield.getSaveStamp()).isNotEmpty();
  }
}
