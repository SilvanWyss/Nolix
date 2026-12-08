/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.optionalbackreferenceondatabase;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.OptionalBackReference;
import ch.nolix.system.objectdata.model.OptionalReference;

/**
 * @author Silvan Wyss
 */
final class OptionalBackReferenceOnDatabaseTest {
  private static final class Person extends AbstractEntity {
    final OptionalReference<Pet> pet = OptionalReference.forEntityTypes(Pet.class);

    Person() {
      initialize();
    }
  }

  private static final class Pet extends AbstractEntity {
    final OptionalBackReference<Person> owner = //
    OptionalBackReference.forBackReferencedFieldNameAndBackReferenceableEntityTypes("pet", Person.class);

    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_isChanged_whenIsLoaded() {
    // setup step 1
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Person.class, Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    final var odie = new Pet();
    nodeDataAdapter.insertEntity(odie);
    final var john = new Person();
    john.pet.setEntity(garfield);
    nodeDataAdapter.insertEntity(john);

    // setup step 1 verification
    assertThat(john.pet.getStoredReferencedEntity()).is(garfield);
    assertThat(garfield.owner.getStoredBackReferencedEntity()).is(john);
    assertThat(odie.owner.isEmpty()).isTrue();

    // setup step 2
    nodeDataAdapter.saveChanges();

    // setup step 3
    final var loadedJohn = nodeDataAdapter.getStoredTableByEntityType(Person.class).getStoredEntityById(john.getId());
    final var loadedOdie = nodeDataAdapter.getStoredTableByEntityType(Pet.class).getStoredEntityById(odie.getId());

    // execute
    loadedJohn.pet.setEntity(loadedOdie);

    // verify
    final var loadedGarfield = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());
    assertThat(loadedJohn.pet.getStoredReferencedEntity()).is(loadedOdie);
    assertThat(loadedGarfield.owner.isEmpty());
    assertThat(loadedOdie.owner.getStoredBackReferencedEntity()).is(loadedJohn);
  }
}
