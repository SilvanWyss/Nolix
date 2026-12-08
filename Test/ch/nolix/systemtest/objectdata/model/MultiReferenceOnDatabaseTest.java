/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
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
final class MultiReferenceOnDatabaseTest {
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

  @Test
  void testCase_whenIsLoadedAndEmpty() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var john = new Person();
    nodeDataAdapter.insertEntity(john);
    nodeDataAdapter.saveChanges();

    // execute
    final var loadedJohn = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());

    // verify
    assertThat(loadedJohn.pets.isEmpty()).isTrue();
  }

  @Test
  void testCase_whenIsLoadedAndNotEmpty() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    final var odie = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    nodeDataAdapter.insertEntity(odie);
    final var john = new Person();
    john.pets.addEntity(garfield);
    john.pets.addEntity(odie);
    nodeDataAdapter.insertEntity(john);
    nodeDataAdapter.saveChanges();

    // execute
    final var loadedJohn = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());

    // verify
    assertThat(loadedJohn.pets.getAllStoredReferencedEntities().getCount()).isEqualTo(2);
    assertThat(loadedJohn.pets.getAllStoredReferencedEntities()).contains(p -> p.hasId(garfield.getId()));
    assertThat(loadedJohn.pets.getAllStoredReferencedEntities()).contains(p -> p.hasId(odie.getId()));
  }

  @Test
  void testCase_whenReferencedEntityIsLoadedAndDeleted() {
    // setup step 1: initialize database
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    final var odie = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    nodeDataAdapter.insertEntity(odie);
    final var john = new Person();
    john.pets.addEntity(garfield);
    john.pets.addEntity(odie);
    nodeDataAdapter.insertEntity(john);
    nodeDataAdapter.saveChanges();

    // setup step 2: prepare changes
    final var loadedGarfield = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());

    // execute & verify
    assertThatRunning(loadedGarfield::delete).throwsException();
  }

  @Test
  void testCase_whenReferencedEntityIsLoadedAndRemovedAndDeleted() {
    // setup step 1: initialize database
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    final var odie = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    nodeDataAdapter.insertEntity(odie);
    final var john = new Person();
    john.pets.addEntity(garfield);
    john.pets.addEntity(odie);
    nodeDataAdapter.insertEntity(john);
    nodeDataAdapter.saveChanges();

    // setup step 2: remove Entity from MultiReference
    final var loadedJohn = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());
    final var loadedGarfield = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());
    loadedJohn.pets.removeEntity(loadedGarfield);
    nodeDataAdapter.saveChanges();

    // setup step 3: prepare deleting Entity
    final var loadedGarfield2 = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());
    loadedGarfield2.delete();

    // execute & verify
    assertThatRunning(nodeDataAdapter::saveChanges).doesNotThrowException();
  }
}
