/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.model;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.midschema.adapter.ISchemaReader;

/**
 * @author Silvan Wyss
 */
public final class TableLoader {
  /**
   * Prevents that an instance of the {@link TableLoader} can be created.
   */
  private TableLoader() {
  }

  /**
   * @param midSchemaReader
   * @return the {@link Table}s loaded with the given midSchemaReader
   */
  public static ExtendedIterable<Table> loadTables(final ISchemaReader midSchemaReader) {
    final var midSchemaTableDtos = midSchemaReader.loadTables();

    return TableMapper.mapMidSchemaTableDtosToLoadedTables(midSchemaTableDtos);
  }
}
