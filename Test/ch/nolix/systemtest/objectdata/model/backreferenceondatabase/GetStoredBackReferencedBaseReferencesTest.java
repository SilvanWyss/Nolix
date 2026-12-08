/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.backreferenceondatabase;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.BackReference;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.Reference;

/**
 * @author Silvan Wyss
 */
final class GetStoredBackReferencedBaseReferencesTest {
  private static final class Person extends AbstractEntity {
    final Reference<Pet> pet = Reference.forEntityTypes(Pet.class);

    Person() {
      initialize();
    }
  }

  private static final class Pet extends AbstractEntity {
    final BackReference<Person> owner = //
    BackReference.forBackReferencedFieldNameAndBackReferenceableEntityTypes("pet", Person.class);

    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_getStoredBackReferencedBaseReferences_whenIsNewAndContainsAny() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Person.class, Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("database").andSchema(schema);
    final var garfield = new Pet();
    nodeDataAdapter.insertEntity(garfield);
    final var john = new Person();
    john.pet.setEntity(garfield);
    nodeDataAdapter.insertEntity(john);

    // execute
    final var result = garfield.owner.getStoredBackReferencedBaseReferences();

    // verify
    assertThat(result).containsExactly(john.pet);
  }

  @Test
  void testCase_getStoredBackReferencedBaseReferences_whenIsNewAndEmpty() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Person.class, Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("database").andSchema(schema);
    final var garfield = new Pet();
    nodeDataAdapter.insertEntity(garfield);

    // execute
    final var result = garfield.owner.getStoredBackReferencedBaseReferences();

    // verify
    assertThat(result).isEmpty();
  }
}
