/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.optionalvalueondatabase;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.OptionalValueField;

/**
 * @author Silvan Wyss
 */
final class OptionalValueOnDatabaseTest {
  private static final class Pet extends AbstractEntity {
    private final OptionalValueField<String> name = OptionalValueField.withValueType(String.class);

    Pet() {
      initialize();
    }

    boolean hasName() {
      return name.containsAny();
    }
  }

  @Test
  void testCase_whenIsEmptyAndSaved() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var garfield = new Pet();
    nodeDataAdapter.insertEntity(garfield);

    // execute
    nodeDataAdapter.saveChanges();

    // verify
    final var loadedGarfield = nodeDataAdapter.getStoredTableByEntityType(Pet.class)
      .getStoredEntityById(garfield.getId());
    assertThat(loadedGarfield.hasName()).isFalse();
  }
}
