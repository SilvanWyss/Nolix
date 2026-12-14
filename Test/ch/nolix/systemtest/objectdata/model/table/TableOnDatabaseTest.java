/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.table;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;

/**
 * @author Silvan Wyss
 */
final class TableOnDatabaseTest {
  private static final class Thing extends AbstractEntity {
    Thing() {
      initialize();
    }
  }

  @Test
  void testCase_containsEntityWithId_whenContainsEntityWithGivenId() {
    // setup step 1: initialize database
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Thing.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var thing = new Thing();
    nodeDataAdapter.insertEntity(thing);
    nodeDataAdapter.saveChanges();

    // setup step 2: gains test unit
    final var testUnit = nodeDataAdapter.getStoredTableByEntityType(Thing.class);

    // execute
    final var result = testUnit.containsEntityWithId(thing.getId());

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_containsEntityWithId_whenDoesNotContainEntityWithGivenId() {
    // setup step 1: initialize database
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Thing.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var thing = new Thing();

    // setup step 2: gains test unit
    final var testUnit = nodeDataAdapter.getStoredTableByEntityType(Thing.class);

    // execute
    final var result = testUnit.containsEntityWithId(thing.getId());

    // verify
    assertThat(result).isFalse();
  }
}
