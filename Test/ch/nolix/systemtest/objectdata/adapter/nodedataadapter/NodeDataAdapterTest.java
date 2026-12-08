/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.adapter.nodedataadapter;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;

/**
 * @author Silvan Wyss
 */
final class NodeDataAdapterTest {
  private static final class Pet extends AbstractEntity {
    Pet() {
      initialize();
    }
  }

  @Test
  void testCase_createEmptyCopy_whenHasChanges() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Pet.class);
    final var testUnit = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    testUnit.insertEntity(new Pet());

    // setup verification
    assertThat(testUnit.hasChanges()).isTrue();

    // execute
    final var result = testUnit.createEmptyCopy();

    // verify
    assertThat(testUnit.hasChanges()).isTrue();
    assertThat(result.isChangeFree()).isTrue();
  }
}
