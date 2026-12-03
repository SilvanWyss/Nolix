/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.foundation.util.IdCreator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.system.objectdata.entitytool.EntityCreator;
import ch.nolix.system.objectdata.schemamapper.ColumnMapper;
import ch.nolix.system.objectdata.schemasearcher.SchemaSearcher;
import ch.nolix.systemapi.midschema.fieldproperty.BaseFieldType;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IEntityTypeSet;
import ch.nolix.systemapi.objectschema.model.ITable;
import ch.nolix.systemapi.objectschema.schemaadapter.SchemaAdapter;

/**
 * @author Silvan Wyss
 */
public final class SchemaInitializer {
  private static final SchemaSearcher SCHEMA_SEARCHER = new SchemaSearcher();

  private static final ch.nolix.system.objectdata.schemamapper.TableMapper TABLE_MAPPER = //
  new ch.nolix.system.objectdata.schemamapper.TableMapper();

  private static final EntityCreator ENTITY_CREATOR = new EntityCreator();

  private static final ColumnMapper COLUMN_MAPPER = new ColumnMapper();

  /**
   * Prevents that an instance of the {@link SchemaInitializer} can be created.
   */
  private SchemaInitializer() {
  }

  /**
   * Initializes the database of the given schemaAdapter with the given
   * entityTypeSet if the database is empty.
   * 
   * @param entityTypeSet
   * @param schemaAdapter
   */
  public static void initializeDatabaseIfDatabaseIsEmpty(
    final IEntityTypeSet entityTypeSet,
    final SchemaAdapter schemaAdapter) {
    if (schemaAdapter.databaseIsEmpty()) {
      initializeDatabase(entityTypeSet, schemaAdapter);
    }
  }

  /**
   * Initializes the database of the given schemaAdapter with the given
   * entityTypeSet.
   * 
   * @param entityTypeSet
   * @param schemaAdapter
   */
  private static void initializeDatabase(
    final IEntityTypeSet entityTypeSet,
    final SchemaAdapter schemaAdapter) {
    final var tables = TABLE_MAPPER.mapSchemaToEmptyTables(entityTypeSet);

    tables.forEach(schemaAdapter::addTable);

    addBaseValueColumnsToTables(tables, entityTypeSet);
    addBaseReferenceColumnsToTables(tables, entityTypeSet, tables);
    addBaseBackReferenceColumnsToTables(tables, entityTypeSet, tables);

    schemaAdapter.saveChanges();
  }

  /**
   * Adds the base value columns of the entity types of the given entityTypeSet to
   * the given tables.
   * 
   * @param tables
   * @param entityTypeSet
   */
  private static void addBaseValueColumnsToTables(
    final ExtendedIterable<ITable> tables,
    final IEntityTypeSet entityTypeSet) {
    for (final var t : tables) {
      final var entityType = SCHEMA_SEARCHER.getEntityTypeByName(entityTypeSet, t.getName());
      addBaseValueColumnsToTable(t, entityType);
    }
  }

  /**
   * Adds the base value columns of the given entityType to the given table.
   * 
   * @param table
   * @param entityType
   */
  private static void addBaseValueColumnsToTable(
    final ITable table,
    final Class<? extends Entity> entityType) {
    final var entity = ENTITY_CREATOR.createEmptyEntityForEntityType(entityType);

    final var baseValuesView = //
    entity
      .getStoredFields()
      .getViewOfStoredSelected(p -> p.getType().getBaseType() == BaseFieldType.BASE_VALUE_FIELD);

    for (final var v : baseValuesView) {
      final var columnId = IdCreator.createIdOf10HexadecimalCharacters();
      final var column = COLUMN_MAPPER.mapFieldToColumn(v, columnId, ImmutableList.createEmpty());

      table.addColumn(column);
    }
  }

  /**
   * Adds the base reference columns of the entity types of the given
   * entityTypeSet to the given tables.
   * 
   * @param tables
   * @param entityTypeSet
   * @param referencableTables
   */
  private static void addBaseReferenceColumnsToTables(
    final ExtendedIterable<ITable> tables,
    final IEntityTypeSet entityTypeSet,
    final ExtendedIterable<ITable> referencableTables) {
    for (final var t : tables) {
      final var entityType = SCHEMA_SEARCHER.getEntityTypeByName(entityTypeSet, t.getName());
      addBaseReferenceColumnsToTable(t, entityType, referencableTables);
    }
  }

  /**
   * Adds the base reference columns of the given entityType to the given table.
   * 
   * @param table
   * @param entityType
   * @param referencableTables
   */
  private static void addBaseReferenceColumnsToTable(
    final ITable table,
    final Class<? extends Entity> entityType,
    final ExtendedIterable<ITable> referencableTables) {
    final var entity = ENTITY_CREATOR.createEmptyEntityForEntityType(entityType);

    final var baseReferencesView = //
    entity
      .getStoredFields()
      .getViewOfStoredSelected(p -> p.getType().getBaseType() == BaseFieldType.BASE_REFERENCE);

    for (final var r : baseReferencesView) {
      final var columnId = IdCreator.createIdOf10HexadecimalCharacters();
      final var column = COLUMN_MAPPER.mapFieldToColumn(r, columnId, referencableTables);

      table.addColumn(column);
    }
  }

  /**
   * Adds the base back reference columns of the entity types of the given
   * entityTypeSet to the given tables.
   * 
   * @param tables
   * @param entityTypeSet
   * @param referencableTables
   */
  private static void addBaseBackReferenceColumnsToTables(
    final ExtendedIterable<ITable> tables,
    final IEntityTypeSet entityTypeSet,
    final ExtendedIterable<ITable> referencableTables) {
    for (final var t : tables) {
      final var entityType = SCHEMA_SEARCHER.getEntityTypeByName(entityTypeSet, t.getName());
      addBaseBackReferenceColumnsToTable(t, entityType, referencableTables);
    }
  }

  /**
   * Adds the base back reference columns of the given entityType to the given
   * table.
   * 
   * @param table
   * @param entityType
   * @param referencableTables
   */
  private static void addBaseBackReferenceColumnsToTable(
    final ITable table,
    final Class<? extends Entity> entityType,
    final ExtendedIterable<ITable> referencableTables) {
    final var entity = ENTITY_CREATOR.createEmptyEntityForEntityType(entityType);

    final var baseBackReferencesView = //
    entity
      .getStoredFields()
      .getViewOfStoredSelected(p -> p.getType().getBaseType() == BaseFieldType.BASE_BACK_REFERENCE);

    for (final var b : baseBackReferencesView) {
      final var columnId = IdCreator.createIdOf10HexadecimalCharacters();
      final var column = COLUMN_MAPPER.mapFieldToColumn(b, columnId, referencableTables);

      table.addColumn(column);
    }
  }
}
