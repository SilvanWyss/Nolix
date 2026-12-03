/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.adapter;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndSchemaCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForNodeDatabaseCaptor;
import ch.nolix.base.argumentcaptor.withargumentcaptor.WithNameCaptor;
import ch.nolix.systemapi.objectdata.model.IEntityTypeSet;

/**
 * @author Silvan Wyss
 */
public final class NodeDataAdapterBuilder
extends ForNodeDatabaseCaptor<WithNameCaptor<AndSchemaCaptor<IEntityTypeSet, NodeDataAdapter>>> {
  /**
   * Creates a new {@link NodeDataAdapterBuilder}.
   */
  private NodeDataAdapterBuilder() {
    super(new WithNameCaptor<>(new AndSchemaCaptor<>()));

    setBuilder(this::buildNodeDataAdapter);
  }

  /**
   * @return a new {@link NodeDataAdapterBuilder}
   */
  public static NodeDataAdapterBuilder createNodeDataAdapter() {
    return new NodeDataAdapterBuilder();
  }

  /**
   * @return a new {@link NodeDataAdapter} with the arguments the current
   *         {@link NodeDataAdapterBuilder} has captured
   */
  private NodeDataAdapter buildNodeDataAdapter() {
    return //
    NodeDataAdapter.forDatabaseNameAndNodeDatabaseAndSchema(
      suArCa().getName(),
      getStoredNodeDatabase(),
      suArCa().suArCa().getStoredSchema());
  }
}
