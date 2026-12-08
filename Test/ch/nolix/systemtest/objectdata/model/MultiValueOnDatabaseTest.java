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
import ch.nolix.system.objectdata.model.MultiValueField;

/**
 * @author Silvan Wyss
 */
final class MultiValueOnDatabaseTest {
  private static final class Round extends AbstractEntity {
    final MultiValueField<Integer> amounts = MultiValueField.withValueType(Integer.class);

    Round() {
      initialize();
    }
  }

  @Test
  void testCase_isSaved_whenIsNewAndContainsValue() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Round.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var round = new Round();
    round.amounts.addValue(10);
    round.amounts.addValue(20);
    round.amounts.addValue(30);
    round.amounts.addValue(40);
    nodeDataAdapter.insertEntity(round);
    nodeDataAdapter.saveChanges();

    // execute
    final var loadedRound = nodeDataAdapter.getStoredTableByEntityType(Round.class).getStoredEntityById(round.getId());

    // verify
    final var loadedValues = loadedRound.amounts.getAllStoredValues();
    assertThat(loadedValues.getCount()).isEqualTo(4);
    assertThat(loadedValues.containsAll(10, 20, 30, 40)).isTrue();
  }

  @Test
  void testCase_isSaved_whenIsNewAndEmpty() {
    // setup
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Round.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var round = new Round();
    nodeDataAdapter.insertEntity(round);
    nodeDataAdapter.saveChanges();

    // execute
    final var loadedRound = nodeDataAdapter.getStoredTableByEntityType(Round.class).getStoredEntityById(round.getId());

    // verify
    assertThat(loadedRound.amounts.isEmpty()).isTrue();
  }

  @Test
  void testCase_removeValue_whenIsLoadedAndContainsValue() {
    // setup step 1
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Round.class);
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("MyDatabase").andSchema(schema);
    final var round = new Round();
    round.amounts.addValue(10);
    round.amounts.addValue(20);
    round.amounts.addValue(30);
    round.amounts.addValue(40);
    nodeDataAdapter.insertEntity(round);
    nodeDataAdapter.saveChanges();

    // setup step 2
    final var loadedRound = nodeDataAdapter.getStoredTableByEntityType(Round.class).getStoredEntityById(round.getId());

    // execute
    loadedRound.amounts.removeValue(40);

    // verify
    final var loadedValues = loadedRound.amounts.getAllStoredValues();
    assertThat(loadedValues.getCount()).isEqualTo(3);
    assertThat(loadedValues.containsAll(10, 20, 30)).isTrue();
  }
}
