/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.entityondatabase;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.baseapi.errorcontrol.generalexception.ChangedResourceException;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.ValueField;

/**
 * @author Silvan Wyss
 */
final class IsSavedTest {
  private static final class Pet extends AbstractEntity {
    final ValueField<Integer> ageInYears = ValueField.withValueType(Integer.class);

    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_isSaved() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    garfield.ageInYears.setValue(5);
    nodeDataAdapter.insertEntity(garfield);

    // execute
    nodeDataAdapter.saveChanges();

    // verify
    assertThat(garfield.isClosed()).isTrue();
  }

  @Test
  void testCase_isSaved_whenIsChangedInTheMeanwhile() {
    // setup step 1: initialize database
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapterA = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfieldA = new Pet();
    garfieldA.ageInYears.setValue(5);
    nodeDataAdapterA.insertEntity(garfieldA);
    nodeDataAdapterA.saveChanges();

    // setup step 2: prepare change
    final var nodeDataAdapterB = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfieldB = nodeDataAdapterB.getStoredTableByEntityType(Pet.class).getStoredEntityById(garfieldA.getId());
    garfieldB.ageInYears.setValue(6);

    // setup step 3: apply change
    final var nodeDataAdapterC = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfieldC = nodeDataAdapterC.getStoredTableByEntityType(Pet.class).getStoredEntityById(garfieldA.getId());
    garfieldC.ageInYears.setValue(6);
    nodeDataAdapterC.saveChanges();

    // execute: try to save change
    assertThatRunning(nodeDataAdapterB::saveChanges)
      .throwsException()
      .ofType(ChangedResourceException.class)
      .withMessage("The data was changed in the meanwhile.");
  }

  @Test
  void testCase_isSaved_whenIsDeletedInTheMeanwhile() {
    // setup step 1: initialize database
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapterA = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfieldA = new Pet();
    garfieldA.ageInYears.setValue(5);
    nodeDataAdapterA.insertEntity(garfieldA);
    nodeDataAdapterA.saveChanges();

    // setup step 2: prepare change
    final var nodeDataAdapterB = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfieldB = nodeDataAdapterB.getStoredTableByEntityType(Pet.class).getStoredEntityById(garfieldA.getId());
    garfieldB.ageInYears.setValue(6);

    // setup step 3: delete the Entity
    final var nodeDataAdapterC = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfieldC = nodeDataAdapterC.getStoredTableByEntityType(Pet.class).getStoredEntityById(garfieldA.getId());
    garfieldC.delete();
    nodeDataAdapterC.saveChanges();

    // execute & verify: try to save changes
    assertThatRunning(nodeDataAdapterB::saveChanges)
      .throwsException()
      .ofType(ChangedResourceException.class)
      .withMessage("The data was changed in the meanwhile.");
  }
}
