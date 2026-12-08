/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model;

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
final class TableTest {
  private static final class Person extends AbstractEntity {
    private final ValueField<String> firstName = ValueField.withValueType(String.class);

    private final ValueField<String> lastName = ValueField.withValueType(String.class);

    String getFirstName() {
      return firstName.getStoredValue();
    }

    String getLastName() {
      return lastName.getStoredValue();
    }

    void setFirstNameAndLastName(final String firstName, final String lastName) {
      this.firstName.setValue(firstName);
      this.lastName.setValue(lastName);
    }
  }

  @Test
  void testCase_getStoredAllEntities() {
    // setup step 1
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var person = new Person();
    person.setFirstNameAndLastName("Donald", "Duck");
    nodeDataAdapter.insertEntity(person);
    nodeDataAdapter.saveChanges();

    // setup step 2
    final var nodeDataAdapter2 = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var testUnit = nodeDataAdapter2.getStoredTableByEntityType(Person.class);

    // execute
    final var result = testUnit.getStoredEntities();

    // verify
    assertThat(result.getCount()).isEqualTo(1);
    final var loadedPerson = result.getStoredAtOneBasedIndex(1);
    assertThat(loadedPerson.getId()).isEqualTo(person.getId());
    assertThat(loadedPerson.getFirstName()).isEqualTo("Donald");
    assertThat(loadedPerson.getLastName()).isEqualTo("Duck");
  }

  @Test
  void testCase_getStoredAllEntities_whenIsEmpty() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Person.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var testUnit = nodeDataAdapter.getStoredTableByEntityType(Person.class);

    // execute
    final var result = testUnit.getStoredEntities();

    // verify
    assertThat(nodeDataAdapter.hasChanges()).isFalse();
    assertThat(result).isEmpty();
  }
}
