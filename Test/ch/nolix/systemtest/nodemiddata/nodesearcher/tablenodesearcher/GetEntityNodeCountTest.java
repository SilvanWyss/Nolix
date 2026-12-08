/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.nodemiddata.nodesearcher.tablenodesearcher;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.nodemiddata.nodesearcher.TableNodeSearcher;

/**
 * @author Silvan Wyss
 */
final class GetEntityNodeCountTest {
  @Test
  void testCase_getEntityNodeCount_whenGivenTableNodeContainsSeveralEntityNodes() {
    // setup
    final var tableNode = MutableNode.fromString("Table(Name(Piece),Column(),Column(),Entity(),Entity(),Entity())");
    final var testUnit = new TableNodeSearcher();

    // execute
    final var result = testUnit.getEntityNodeCount(tableNode);

    // verify
    assertThat(result).isEqualTo(3);
  }

  @Test
  void testCase_getEntityNodeCount_whenGivenTableNodeIsNull() {
    // setup
    final var testUnit = new TableNodeSearcher();

    // execute & verify
    assertThatRunning(() -> testUnit.getEntityNodeCount(null)).throwsException();
  }
}
