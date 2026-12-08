/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.adapter.nodedataadapter;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.EntityTypeSet;

/**
 * @author Silvan Wyss
 */
final class ConstructorTest {
  @Test
  void testCase_constructor_whenGivenDatabaseIsEmpty() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();

    // execute
    final var result = //
    NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(EntityTypeSet.EMPTY_SCHEMA);

    // verify
    assertThat(result.getSaveCount()).isEqualTo(0);
    assertThat(result.isChangeFree()).isTrue();
  }

  @Test
  void testCase_constructor_whenGivenDatabaseIsNotValid() {
    // setup
    final var nodeDatabase = MutableNode.fromString("x(y,z)");

    // execute & verify
    assertThatRunning(
      () -> NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(EntityTypeSet.EMPTY_SCHEMA) //
    )
      .throwsException()
      .withMessage("The database has a schema that does not suit.");
  }
}
