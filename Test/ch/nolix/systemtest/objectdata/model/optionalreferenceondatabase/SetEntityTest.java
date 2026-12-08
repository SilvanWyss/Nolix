/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.optionalreferenceondatabase;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.OptionalReference;

/**
 * @author Silvan Wyss
 */
final class SetEntityTest {
  private static final class Pet extends AbstractEntity {
    // This class is a sub class without additional methods.
  }

  private static final class Person extends AbstractEntity {
    final OptionalReference<Pet> pet = OptionalReference.forEntityTypes(Pet.class);

    Person() {
      initialize();
    }
  }

  @Test
  void testCase_setEntity_whenParentEntityBelongsToTableAndSetEntityDoesNot() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var john = new Person();
    nodeDataAdapter.insertEntity(john);
    final var garfield = new Pet();

    // execute
    john.pet.setEntity(garfield);

    // verify
    assertThat(garfield.belongsToTable()).isTrue();
  }

  @Test
  void testCase_setEntity_whenParentEntityBelongsToTableAndSetEntityDoesNot_andIsSaved() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var john = new Person();
    nodeDataAdapter.insertEntity(john);
    final var garfield = new Pet();

    // execute
    john.pet.setEntity(garfield);
    nodeDataAdapter.saveChanges();

    // verify
    final var loadedJohn = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());
    final var loadedGarfield = //
    nodeDataAdapter.getStoredTableByEntityType(Pet.class).getStoredEntityById(garfield.getId());
    assertThat(loadedJohn.pet.getStoredReferencedEntity()).is(loadedGarfield);
  }
}
