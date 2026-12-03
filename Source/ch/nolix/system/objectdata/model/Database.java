/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.resourcecontrol.closecontroller.CloseController;
import ch.nolix.base.resourcecontrol.resourcevalidator.ResourceValidator;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.resourcecontrol.closecontroller.ICloseController;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.middata.adapter.DataAdapterAndSchemaReader;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IDatabase;
import ch.nolix.systemapi.objectdata.model.IEntityTypeSet;
import ch.nolix.systemapi.objectdata.model.ITable;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public final class Database implements IDatabase {
  private final IEntityTypeSet entityTypeSet;

  private final ITime schemaTimestamp;

  private final ExtendedIterable<Table<Entity>> tables;

  private final DataAdapterAndSchemaReader midDataAdapterAndSchemaReader;

  private final ICloseController closeController = CloseController.forElement(this);

  /**
   * Creates a new {@link Database} with the given entityTypeSet and
   * midDataAdapterAndSchemaReader.
   * 
   * @param entityTypeSet
   * @param midDataAdapterAndSchemaReader
   */
  private Database(
    final IEntityTypeSet entityTypeSet,
    final DataAdapterAndSchemaReader midDataAdapterAndSchemaReader) {
    ResourceValidator.assertIsOpen(midDataAdapterAndSchemaReader);
    Validator.assertThat(entityTypeSet).thatIsNamed(IEntityTypeSet.class).isNotNull();

    this.entityTypeSet = entityTypeSet;
    this.schemaTimestamp = midDataAdapterAndSchemaReader.getSchemaTimestamp();
    this.midDataAdapterAndSchemaReader = midDataAdapterAndSchemaReader;
    createCloseDependencyTo(this.midDataAdapterAndSchemaReader);
    this.tables = TableLoader.loadTablesForDatabase(this);
  }

  /**
   * @param entityTypeSet
   * @param midDataAdapterAndSchemaReader
   * @return a new {@link Database} with the given entityTypeSet and
   *         midDataAdapterAndSchemaReader
   * @throws RuntimeException if the given entityTypeSet is null
   * @throws RuntimeException if the given midDataAdapterAndSchemaReader is null
   *                          or closed
   */
  public static Database withEntityTypeSetAndMidDataAdapterAndSchemaReader(
    final IEntityTypeSet entityTypeSet,
    final DataAdapterAndSchemaReader midDataAdapterAndSchemaReader) {
    return new Database(entityTypeSet, midDataAdapterAndSchemaReader);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IEntityTypeSet getEntityTypeSet() {
    return entityTypeSet;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getName() {
    return getStoredMidDataAdapterAndSchemaReader().getDatabaseName();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITime getSchemaTimestamp() {
    return schemaTimestamp;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DatabaseObjectState getState() {
    if (getStoredMidDataAdapterAndSchemaReader().isClosed()) {
      return DatabaseObjectState.CLOSED;
    }

    if (getStoredTables().containsMatching(ITable::isEdited)) {
      return DatabaseObjectState.EDITED;
    }

    return DatabaseObjectState.UNEDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ICloseController getStoredCloseController() {
    return closeController;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <E extends Entity> ExtendedIterable<E> getStoredEntitiesByType(final Class<E> type) {
    final var table = getStoredTableByEntityType(type);

    return table.getStoredEntities();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public <E extends Entity> ITable<E> getStoredTableByEntityType(final Class<E> entityType) {
    final var tableName = entityType.getSimpleName();

    return (ITable<E>) getStoredTableByName(tableName);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITable<Entity> getStoredTableByName(final String name) {
    return getStoredTables().getStoredFirst(t -> t.hasName(name));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<? extends ITable<Entity>> getStoredTables() {
    return tables;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public <E extends Entity> IDatabase insertEntity(final E entity) {
    final var entityType = (Class<E>) entity.getClass();
    final var table = getStoredTableByEntityType(entityType);

    table.insertEntity(entity);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isClosed() {
    return getStoredMidDataAdapterAndSchemaReader().isClosed();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return true;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isDeleted() {
    return getState() == DatabaseObjectState.DELETED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEdited() {
    return getState() == DatabaseObjectState.EDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isLoaded() {
    return getState() == DatabaseObjectState.UNEDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isNew() {
    return getState() == DatabaseObjectState.NEW;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void noteClose() {
    for (final var t : tables) {
      t.close();
    }

    midDataAdapterAndSchemaReader.close();
  }

  /**
   * @return the {@link DataAdapterAndSchemaReader} of the current
   *         {@link Database}
   */
  DataAdapterAndSchemaReader getStoredMidDataAdapterAndSchemaReader() {
    return midDataAdapterAndSchemaReader;
  }
}
