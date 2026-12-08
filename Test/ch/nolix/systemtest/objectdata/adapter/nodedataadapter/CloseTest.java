/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.adapter.nodedataadapter;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.EntityTypeSet;

/**
 * @author Silvan Wyss
 */
final class CloseTest {
  @Test
  void testCase_close_whenIsClosed() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    try ( //
    final var testUnit = //
    NodeDataAdapter
      .forNodeDatabase(nodeDatabase)
      .withName("MyDatabase")
      .andSchema(EntityTypeSet.EMPTY_SCHEMA)) {
      testUnit.close();

      // setup verification
      assertThat(testUnit.isClosed()).isTrue();

      // execute
      testUnit.close();

      // verify
      assertThat(testUnit.isClosed()).isTrue();
    }
  }

  @Test
  void testCase_close_whenIsOpen() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    try ( //
    final var testUnit = //
    NodeDataAdapter
      .forNodeDatabase(nodeDatabase)
      .withName("MyDatabase")
      .andSchema(EntityTypeSet.EMPTY_SCHEMA)) {
      // setup verification
      assertThat(testUnit.isOpen()).isTrue();

      // execute
      testUnit.close();

      // verify
      assertThat(testUnit.isClosed()).isTrue();
    }
  }
}
