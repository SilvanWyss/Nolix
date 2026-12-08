/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.multireferenceondatabase;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.MultiReference;

/**
 * @author Silvan Wyss
 */
final class AddEntityTest {
  private static final class Person extends AbstractEntity {
    final MultiReference<Pet> pets = MultiReference.forEntityTypes(Pet.class);

    Person() {
      initialize();
    }
  }

  private static final class Pet extends AbstractEntity {
    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_addEntity_whenParentEntityBelongsToTableAndAddedEntityDoesNot() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var john = new Person();
    nodeDataAdapter.insertEntity(john);
    final var garfield = new Pet();

    // execute
    john.pets.addEntity(garfield);

    // verify
    assertThat(garfield.belongsToTable()).isTrue();
  }

  @Test
  void testCase_addEntity_whenParentEntityBelongsToTableAndAddedEntityDoesNot_andIsSaved() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var john = new Person();
    nodeDataAdapter.insertEntity(john);
    final var garfield = new Pet();

    // execute
    john.pets.addEntity(garfield);
    nodeDataAdapter.saveChanges();

    // verify
    final var loadedJohn = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());
    final var loadedGarfield = //
    nodeDataAdapter.getStoredTableByEntityType(Pet.class).getStoredEntityById(garfield.getId());
    assertThat(loadedJohn.pets.getAllStoredReferencedEntities().getStoredSingle()).is(loadedGarfield);
  }
}
