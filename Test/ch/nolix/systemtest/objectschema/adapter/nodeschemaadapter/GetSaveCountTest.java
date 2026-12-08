/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectschema.adapter.nodeschemaadapter;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectschema.adapter.NodeSchemaAdapter;
import ch.nolix.system.objectschema.model.Table;

/**
 * @author Silvan Wyss
 */
final class GetSaveCountTest {
  @Test
  void testCase_getSaveCount_whenIsNew() {
    // setup
    final var testUnit = NodeSchemaAdapter.forNodeDatabase("MyDatabase", MutableNode.createEmpty());

    // execute
    final var result = testUnit.getSaveCount();

    // verify
    assertThat(result).isEqualTo(0);
  }

  @Test
  void testCase_getSaveCount_whenSavesChangesAndResetsFor1Times() {
    // setup
    final var testUnit = NodeSchemaAdapter.forNodeDatabase("MyDatabase", MutableNode.createEmpty());
    testUnit.addTable(Table.withName("MyTable1"));
    testUnit.saveChanges();

    // execute
    final var result = testUnit.getSaveCount();

    // verify
    assertThat(result).isEqualTo(1);
  }

  @Test
  void testCase_getSaveCount_whenSavesChangesAndResetsFor2Times() {
    // setup
    final var testUnit = NodeSchemaAdapter.forNodeDatabase("MyDatabase", MutableNode.createEmpty());
    testUnit.addTable(Table.withName("MyTable1"));
    testUnit.saveChanges();
    testUnit.addTable(Table.withName("MyTable2"));
    testUnit.saveChanges();

    // execute
    final var result = testUnit.getSaveCount();

    // verify
    assertThat(result).isEqualTo(2);
  }
}
