/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectschema.adapter;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectschema.adapter.NodeSchemaAdapter;
import ch.nolix.system.objectschema.model.Table;

/**
 * @author Silvan Wyss
 */
final class NodeSchemaAdapterTest {
  @Test
  void testCase_addTable_whenSavesChangesAndResets() {
    // setup
    final var database = MutableNode.createEmpty();
    final var testUnit = NodeSchemaAdapter.forNodeDatabase("MyDatabase", database);

    // execute
    testUnit.addTable(Table.withName("MyTable")).saveChanges();

    // verify part 1
    assertThat(testUnit.isChangeFree()).isTrue();
    assertThat(testUnit.getStoredTables().getCount()).isEqualTo(1);
    assertThat(testUnit.getStoredTables().containsOneMatching(t -> t.hasName("MyTable")));

    // verify part 2
    final var tableNodes = database.getStoredChildNodesWithHeader("Table");
    assertThat(tableNodes.containsOne()).isTrue();
    final var tableNode = tableNodes.getStoredFirstNonNull();
    final var nameNode = tableNode.getStoredFirstChildNodeWithHeader("Name");
    assertThat(nameNode.getSingleChildNodeHeader()).isEqualTo("MyTable");
  }

  @Test
  void testCase_creation() {
    // setup
    final var database = MutableNode.createEmpty();

    // setup verification
    assertThat(database.isBlank()).isTrue();

    // execute
    final var testUnit = NodeSchemaAdapter.forNodeDatabase("MyDatabase", database);

    // verify part 1
    assertThat(testUnit.isChangeFree());

    // verify part 2
    assertThat(database.getHeader()).isEqualTo("Database");
    assertThat(database.getChildNodeCount()).isEqualTo(2);
    assertThat(database.getStoredChildNodeAtOneBasedIndex(1).getHeader()).isEqualTo("DatabaseProperties");
    assertThat(database.getStoredChildNodeAtOneBasedIndex(2).getHeader()).isEqualTo("EntityIndexes");
  }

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
