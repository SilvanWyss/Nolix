/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.multireference;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.MultiReference;
import ch.nolix.system.objectdata.model.OptionalBackReference;

/**
 * @author Silvan Wyss
 */
final class MultiReferenceWithOptionalBackReferencesTest {
  private static final class Person extends AbstractEntity {
    final MultiReference<Pet> pets = MultiReference.forEntityTypes(Pet.class);

    Person() {
      initialize();
    }
  }

  private static final class Pet extends AbstractEntity {
    final OptionalBackReference<Person> owner = //
    OptionalBackReference.forBackReferencedFieldNameAndBackReferenceableEntityTypes("pets", Person.class);

    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_isSaved_whenContainsSeveral() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Person.class, Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var garfield = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    final var simba = new Pet();
    nodeDataAdapter.insertEntity(simba);
    final var odie = new Pet();
    nodeDataAdapter.insertEntity(odie);
    final var john = new Person();
    john.pets.addEntity(garfield);
    john.pets.addEntity(simba);
    john.pets.addEntity(odie);
    nodeDataAdapter.insertEntity(john);
    nodeDataAdapter.saveChanges();

    // execute
    final var loadedJohn = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());

    // verify
    final var loadedGarfield = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());
    final var loadedSimba = nodeDataAdapter.getStoredTableByEntityType(Pet.class).getStoredEntityById(simba.getId());
    final var loadedOdie = nodeDataAdapter.getStoredTableByEntityType(Pet.class).getStoredEntityById(odie.getId());
    assertThat(loadedJohn.pets.getAllStoredReferencedEntities())
      .containsExactlyInSameOrder(loadedGarfield, loadedSimba, loadedOdie);
    assertThat(loadedGarfield.owner.getStoredBackReferencedEntity()).is(loadedJohn);
    assertThat(loadedSimba.owner.getStoredBackReferencedEntity()).is(loadedJohn);
    assertThat(loadedOdie.owner.getStoredBackReferencedEntity()).is(loadedJohn);
  }

  @Test
  void testCase_removeEntity_whenContainsEntity() {
    // setup step 1
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Person.class, Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var garfield = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    final var simba = new Pet();
    nodeDataAdapter.insertEntity(simba);
    final var odie = new Pet();
    nodeDataAdapter.insertEntity(odie);
    final var john = new Person();
    john.pets.addEntity(garfield);
    john.pets.addEntity(simba);
    john.pets.addEntity(odie);
    nodeDataAdapter.insertEntity(john);
    nodeDataAdapter.saveChanges();

    // setup step 2
    final var loadedJohn1 = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());
    final var loadedOdie1 = nodeDataAdapter.getStoredTableByEntityType(Pet.class).getStoredEntityById(odie.getId());

    // execute
    loadedJohn1.pets.removeEntity(loadedOdie1);
    loadedOdie1.delete();
    nodeDataAdapter.saveChanges();

    // verify part 1
    assertThat(loadedJohn1.pets.referencesEntity(loadedOdie1)).isFalse();

    // verify part 2
    final var loadedJohn2 = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());
    final var loadedGarfield2 = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());
    final var loadedSimba2 = nodeDataAdapter.getStoredTableByEntityType(Pet.class).getStoredEntityById(simba.getId());
    assertThat(loadedJohn2.pets.getAllStoredReferencedEntities()).containsExactlyInSameOrder(loadedGarfield2,
      loadedSimba2);
  }
}
