/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.system.objectdata.schemasearcher.SchemaSearcher;
import ch.nolix.systemapi.midschema.model.TableDto;
import ch.nolix.systemapi.objectdata.model.Entity;

/**
 * @author Silvan Wyss
 */
public final class TableMapper {
  private static final SchemaSearcher SCHEMA_SEARCHER = new SchemaSearcher();

  /**
   * Prevents that an instance of the {@link TableMapper} can be created.
   */
  private TableMapper() {
  }

  /**
   * @param midTableDto
   * @param database
   * @return a new {@link Table} without columns from the given midTableDto for
   *         the given database
   */
  @SuppressWarnings("unchecked")
  public static Table<Entity> mapMidSchemaTableDtoToTableWithoutColumns(
    final TableDto midTableDto,
    final Database database) {
    final var tableName = midTableDto.name();
    final var tableId = midTableDto.id();
    final var entityTypeSet = database.getEntityTypeSet();
    final var entityType = (Class<Entity>) (SCHEMA_SEARCHER.getEntityTypeByName(entityTypeSet, tableName));

    return Table.withParentDatabaseAndNameAndIdAndEntityType(database, tableName, tableId, entityType);
  }
}
