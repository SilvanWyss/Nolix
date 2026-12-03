/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.model;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.midschema.model.TableDto;

/**
 * @author Silvan Wyss
 */
public final class TableMapper {
  /**
   * Prevents that an instance of the {@link TableMapper} can be created.
   */
  private TableMapper() {
  }

  /**
   * @param midSchemaTableDtos
   * @return new loaded {@link Table}s from the given midSchemaTableDtos
   */
  public static ExtendedIterable<Table> mapMidSchemaTableDtosToLoadedTables(
    final ExtendedIterable<TableDto> midSchemaTableDtos) {
    final var tables = mapMidSchemaTableDtosToEmptyLoadedTables(midSchemaTableDtos);

    for (final var t : tables) {
      final var id = t.getId();
      final var midschemaTableDto = midSchemaTableDtos.getStoredFirst(m -> m.id().equals(id));
      final var columns = ColumnMapper.mapMidSchemaTableDtoToLoadedColumns(midschemaTableDto, tables);

      columns.forEach(t::addColumnAttribute);
    }

    return tables;
  }

  /**
   * @param midSchemaTableDtos
   * @return new empty loaded tables from the given midSchemaTableDtos
   */
  private static ExtendedIterable<Table> mapMidSchemaTableDtosToEmptyLoadedTables(
    final ExtendedIterable<TableDto> midSchemaTableDtos) {
    return midSchemaTableDtos.to(TableMapper::mapMidSchemaTableDtoToEmptyTable);
  }

  /**
   * @param midSchemaTableDto
   * @return a new empty loaded {@link Table} from the given midSchemaTableDto
   */
  private static Table mapMidSchemaTableDtoToEmptyTable(final TableDto midSchemaTableDto) {
    final var id = midSchemaTableDto.id();
    final var name = midSchemaTableDto.name();
    final var table = Table.withIdAndName(id, name);

    table.setLoaded();

    return table;
  }
}
