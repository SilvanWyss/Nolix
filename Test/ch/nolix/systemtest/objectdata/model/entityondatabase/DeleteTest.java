/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.entityondatabase;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.ValueField;

/**
 * @author Silvan Wyss
 */
final class DeleteTest {
  private static final class Pet extends AbstractEntity {
    final ValueField<Integer> ageInYears = ValueField.withValueType(Integer.class);

    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_delete_whenIsClosed() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    garfield.ageInYears.setValue(5);
    nodeDataAdapter.insertEntity(garfield);
    nodeDataAdapter.saveChanges();

    // execute & verify
    assertThatRunning(garfield::delete).throwsException();
  }

  @Test
  void testCase_delete_whenIsLoaded() {
    // setup step 1
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    garfield.ageInYears.setValue(5);
    nodeDataAdapter.insertEntity(garfield);
    nodeDataAdapter.saveChanges();

    // setup step 2
    final var loadedGarfield = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());

    // execute part 1
    loadedGarfield.delete();

    // verify part 1
    assertThat(loadedGarfield.isDeleted()).isTrue();

    // execute part 2
    nodeDataAdapter.saveChanges();

    // verify part 2
    assertThat(loadedGarfield.isClosed());
    assertThat(
      nodeDataAdapter
        .getStoredTableByEntityType(Pet.class)
        .getStoredEntities()
        .containsNoMatching(e -> e.hasId(garfield.getId())));
  }
}
