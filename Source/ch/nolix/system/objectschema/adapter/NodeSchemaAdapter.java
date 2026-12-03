/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.adapter;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.base.environment.filesystem.FileAccessor;
import ch.nolix.baseapi.commontype.stringtool.RegularExpressionPatternCatalog;
import ch.nolix.baseapi.document.node.IMutableNode;

/**
 * @author Silvan Wyss
 */
public final class NodeSchemaAdapter extends AbstractSchemaAdapter {
  /**
   * Creates a new {@link NodeSchemaAdapter} with the given databaseName and
   * nodeDatabase.
   * 
   * @param databaseName
   * @param nodeDatabase
   */
  private NodeSchemaAdapter(final String databaseName, final IMutableNode<?> nodeDatabase) {
    super(databaseName, ch.nolix.system.nodemidschema.adapter.NodeSchemaAdapter.forNodeDatabase(nodeDatabase));
  }

  /**
   * @param databaseName
   * @param nodeDatabase
   * @return a new {@link NodeSchemaAdapter} for the database with the given
   *         databaseName in the given nodeDatabase
   */
  public static NodeSchemaAdapter forNodeDatabase(final String databaseName, final IMutableNode<?> nodeDatabase) {
    return new NodeSchemaAdapter(databaseName, nodeDatabase);
  }

  /**
   * @param filePath
   * @return a new {@link NodeSchemaAdapter} for the node database in the file
   *         with the given filePath
   */
  public static NodeSchemaAdapter forFileNodeDatabase(final String filePath) {
    final var fileName = FileAccessor.withFilePath(filePath).getName();
    final var databaseName = RegularExpressionPatternCatalog.DOT_PATTERN.split(fileName)[0];
    final var nodeDatabase = MutableNode.fromFile(filePath);

    return new NodeSchemaAdapter(databaseName, nodeDatabase);
  }
}
