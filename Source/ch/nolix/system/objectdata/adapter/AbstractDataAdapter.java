/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.adapter;

import java.util.function.Supplier;

import ch.nolix.base.resourcecontrol.closecontroller.CloseController;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.resourcecontrol.closecontroller.GroupCloseable;
import ch.nolix.baseapi.resourcecontrol.closecontroller.ICloseController;
import ch.nolix.system.objectdata.model.Database;
import ch.nolix.system.objectdata.model.SchemaInitializer;
import ch.nolix.system.objectdata.persistence.DatabasePersister;
import ch.nolix.systemapi.middata.adapter.DataAdapterAndSchemaReader;
import ch.nolix.systemapi.objectdata.adapter.DataAdapter;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IEntityTypeSet;
import ch.nolix.systemapi.objectdata.model.ITable;
import ch.nolix.systemapi.objectschema.schemaadapter.SchemaAdapter;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractDataAdapter implements DataAdapter {
  private static final DatabasePersister DATABASE_PERSISTER = new DatabasePersister();

  private final String databaseName;

  private final IEntityTypeSet entityTypeSet;

  private final ICloseController closeController = CloseController.forElement(this);

  private int saveCount;

  private Database database;

  private DataAdapterAndSchemaReader midDataAdapterAndSchemaReader;

  /**
   * Creates a new {@link AbstractDataAdapter} with the given databaseName,
   * entityTypeSet, schemaAdapter and midDataAdapterAndSchemaReader.
   * 
   * @param databaseName
   * @param entityTypeSet
   * @param schemaAdapter
   * @param midDataAdapterAndSchemaReader
   */
  protected AbstractDataAdapter(
    final String databaseName,
    final IEntityTypeSet entityTypeSet,
    final SchemaAdapter schemaAdapter,
    final Supplier<DataAdapterAndSchemaReader> midDataAdapterAndSchemaReader) {
    Validator.assertThat(databaseName).thatIsNamed("database name").isNotBlank();

    SchemaInitializer.initializeDatabaseIfDatabaseIsEmpty(entityTypeSet, schemaAdapter);
    schemaAdapter.close();

    this.midDataAdapterAndSchemaReader = midDataAdapterAndSchemaReader.get();
    this.databaseName = databaseName;
    this.entityTypeSet = entityTypeSet;

    this.database = //
    Database.withEntityTypeSetAndMidDataAdapterAndSchemaReader(
      entityTypeSet,
      this.midDataAdapterAndSchemaReader.createEmptyCopy());

    createCloseDependencyTo(this.midDataAdapterAndSchemaReader);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void createCloseDependencyTo(final GroupCloseable element) {
    DataAdapter.super.createCloseDependencyTo(element);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getDatabaseName() {
    return databaseName;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final int getSaveCount() {
    return saveCount;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ICloseController getStoredCloseController() {
    return closeController;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final <E extends Entity> E getStoredEntityByTypeAndId(final Class<E> type, final String id) {
    final var table = getStoredTableByEntityType(type);

    return table.getStoredEntityById(id);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final <E extends Entity> ITable<E> getStoredTableByEntityType(
    final Class<E> entityType) {
    return database.getStoredTableByEntityType(entityType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean hasChanges() {
    return database.isEdited();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final DataAdapter insertEntity(final Entity entity) {
    database.insertEntity(entity);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void noteClose() {
    database.close();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final synchronized void reset() {
    database.close();

    midDataAdapterAndSchemaReader = midDataAdapterAndSchemaReader.createEmptyCopy();

    database = Database.withEntityTypeSetAndMidDataAdapterAndSchemaReader(entityTypeSet, midDataAdapterAndSchemaReader);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final synchronized void saveChanges() {
    try {
      saveChangesAndIncrementSaveCount();
    } finally {
      reset();
    }
  }

  /**
   * @return the schema of the current {@link AbstractDataAdapter}
   */
  protected final IEntityTypeSet getSchema() {
    return entityTypeSet;
  }

  /**
   * Saves the changes of the current {@link AbstractDataAdapter} and increments
   * its save count.
   */
  private synchronized void saveChangesAndIncrementSaveCount() {
    DATABASE_PERSISTER.persistDatabaseChangesTransactional(database, midDataAdapterAndSchemaReader);

    saveCount++;
  }
}
