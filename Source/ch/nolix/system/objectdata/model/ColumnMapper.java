/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.midschema.model.ColumnDto;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IColumn;
import ch.nolix.systemapi.objectdata.model.ITable;

/**
 * @author Silvan Wyss
 */
public final class ColumnMapper {

  /**
   * Prevents that an instance of the {@link ColumnMapper} can be created.
   */
  private ColumnMapper() {
  }

  /**
   * @param midSchemaColumnDto
   * @param parentTable
   * @param tables
   * @return a new {@link IColumn} from the given midSchemaColumnDto with the
   *         given parentTable. The referenceable {@link ITable}s and the back
   *         referenceable {@link IColumn}s of the created {@link IColumn} are
   *         taken from the given tables
   */
  public static IColumn mapMidSchemaColumnDtoToColumn(
    final ColumnDto midSchemaColumnDto,
    final Table<Entity> parentTable,
    final ExtendedIterable<? extends ITable<Entity>> tables) {
    final var id = midSchemaColumnDto.id();
    final var name = midSchemaColumnDto.name();
    final var fieldType = midSchemaColumnDto.fieldType();

    @SuppressWarnings("unchecked")
    final var dataTypeClass = (Class<Object>) midSchemaColumnDto.dataType().getDataTypeClass();

    final var referenceableTableIds = midSchemaColumnDto.referenceableTableIds();
    final var referenceableTables = tables.getStoredSelected(t -> referenceableTableIds.containsMatching(t::hasId));
    final var columns = tables.toMultiples(ITable::getStoredColumns);
    final var backReferenceableColumnIds = midSchemaColumnDto.backReferenceableColumnIds();
    final var backReferenceableColumns = columns.getStoredSelected(c -> backReferenceableColumnIds.contains(c.getId()));

    return //
    Column.withParentTableAndIdAndNameAndFieldTypeAndDataTypeClassAndReferenceableTablesAndBackReferenceableColumns(
      parentTable,
      id,
      name,
      fieldType,
      dataTypeClass,
      referenceableTables,
      backReferenceableColumns);
  }
}
