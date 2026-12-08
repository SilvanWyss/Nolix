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
final class GetStoredEntityTest {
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
  void testCase_getStoredEntity_whenIsLoadedAndNotEmpty() {
    // setup step 1
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    final var john = new Person();
    john.pet.setEntity(garfield);
    nodeDataAdapter.insertEntity(john);
    nodeDataAdapter.saveChanges();

    // setup step 2
    final var loadedJohn = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());

    // execute
    final var result = loadedJohn.pet.getStoredReferencedEntity();

    // verify
    assertThat(result.getId()).isEqualTo(garfield.getId());
  }

  @Test
  void testCase_getStoredEntity_whenIsNewAndNotEmpty() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class, Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    final var john = new Person();
    john.pet.setEntity(garfield);
    nodeDataAdapter.insertEntity(john);

    // execute
    final var result = john.pet.getStoredReferencedEntity();

    // verify
    assertThat(result).is(garfield);
  }
}
