/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import java.util.Optional;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.programcontrol.property.LazyCalculatedProperty;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.objectdata.entitytool.EntityCreator;
import ch.nolix.system.objectdata.modelexaminer.EntityExaminer;
import ch.nolix.system.objectdata.modelexaminer.TableExaminer;
import ch.nolix.system.objectdata.modelsearcher.TableSearcher;
import ch.nolix.system.objectdata.modelvalidator.TableValidator;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.middata.adapter.DataAdapterAndSchemaReader;
import ch.nolix.systemapi.middata.model.EntityLoadingDto;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IColumn;
import ch.nolix.systemapi.objectdata.model.IDatabase;
import ch.nolix.systemapi.objectdata.model.ITable;

/**
 * @author Silvan Wyss
 * @param <E> the type of the {@link Entity}s of a {@link Table}.
 */
public final class Table<E extends Entity> implements ITable<E> {
  private static final TableSearcher TABLE_TOOL = new TableSearcher();

  private static final TableExaminer TABLE_EXAMINER = new TableExaminer();

  private static final TableValidator TABLE_VALIDATOR = new TableValidator();

  private static final EntityCreator ENTITY_CREATOR = new EntityCreator();

  private static final EntityExaminer ENTITY_EXAMINER = new EntityExaminer();

  private static final EntityFiller ENTITY_FILLER = new EntityFiller();

  private final Database parentDatabase;

  private final String name;

  private final String memberId;

  private final Class<E> entityClass;

  private final LazyCalculatedProperty<ExtendedIterable<IColumn>> columnsThatReferenceCurrentTable = //
  LazyCalculatedProperty.forValueCreator(() -> TABLE_TOOL.getStoredColumnsThatReferenceTable(this));

  private boolean loadedAllEntitiesInLocalData;

  private final LinkedList<IColumn> memberColumns = LinkedList.createEmpty();

  private final LinkedList<E> entitiesInLocalData = LinkedList.createEmpty();

  /**
   * Creates a new {@link Table} with the given parentDatabase, name, id and
   * entityClass.
   * 
   * @param parentDatabase
   * @param name
   * @param id
   * @param entityClass
   */
  private Table(
    final Database parentDatabase,
    final String name,
    final String id,
    final Class<E> entityClass) {
    Validator.assertThat(parentDatabase).thatIsNamed("parent Database").isNotNull();
    Validator.assertThat(name).thatIsNamed(LowerCaseVariableNameCatalog.NAME).isNotBlank();
    Validator.assertThat(id).thatIsNamed(LowerCaseVariableNameCatalog.ID).isNotBlank();
    Validator.assertThat(entityClass).thatIsNamed("entity class").isNotNull();

    this.parentDatabase = parentDatabase;
    this.name = name;
    memberId = id;
    this.entityClass = entityClass;
  }

  /**
   * @param parentDatabase
   * @param name
   * @param id
   * @param entityType
   * @param <T>            the type of the entities of the new {@link Table}
   * @return a new {@link Table} with the given parentDatabase, name, id and
   *         entityType
   */
  static <T extends Entity> Table<T> withParentDatabaseAndNameAndIdAndEntityType(
    final Database parentDatabase,
    final String name,
    final String id,
    final Class<T> entityType) {
    return new Table<>(parentDatabase, name, id, entityType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToDatabase() {
    return true;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsEntityWithId(final String id) {
    return getStoredMidDataDataAdapterAndSchemaReader().tableContainsEntity(getName(), id);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getEntityCount() {
    var entityCount = getStoredMidDataDataAdapterAndSchemaReader().getEntityCount(getName());

    for (final var e : getStoredEntitiesInLocalData()) {
      if (e.isNew()) {
        entityCount++;
      } else if // NOSONAR: When an Entity is new it is not deleted.
      (e.isDeleted()) {
        entityCount--;
      }
    }

    return entityCount;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Class<E> getEntityType() {
    return entityClass;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getId() {
    return memberId;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getName() {
    return name;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Optional<E> getOptionalStoredEntityById(final String id) {
    final var entity = getStoredEntitiesInLocalData().getOptionalStoredFirst(e -> e.hasId(id));

    if (entity.isEmpty()) {
      if (getStoredMidDataDataAdapterAndSchemaReader().tableContainsEntity(getName(), id)) {
        addEntityWithIdWhenIsNotAdded(id);

        return Optional.of(getStoredEntityByIdWhenIsInLocalData(id));
      }

      return Optional.empty();
    }

    return entity;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DatabaseObjectState getState() {
    if (parentDatabase.isClosed()) {
      return DatabaseObjectState.CLOSED;
    }

    if (getStoredEntitiesInLocalData().containsMatching(ENTITY_EXAMINER::isNewOrEditedOrDeleted)) {
      return DatabaseObjectState.EDITED;
    }

    return DatabaseObjectState.UNEDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<IColumn> getStoredColumns() {
    return memberColumns;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<IColumn> getStoredColumnsThatReferenceMe() {
    return columnsThatReferenceCurrentTable.getStoredValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<E> getStoredEntities() {
    loadAllEntitiesInLocalDataIfNotLoaded();

    return entitiesInLocalData;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<E> getStoredEntitiesInLocalData() {
    return entitiesInLocalData;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E getStoredEntityById(final String id) {
    final var entity = getStoredEntitiesInLocalData().getOptionalStoredFirst(e -> e.hasId(id));

    if (entity.isEmpty()) {
      addEntityWithIdWhenIsNotAdded(id);

      return getStoredEntityByIdWhenIsInLocalData(id);
    }

    return entity.get();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IDatabase getStoredParentDatabase() {
    return parentDatabase;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITable<E> insertEntity(final E entity) {
    final var baseEntity = (AbstractBaseEntity) entity;

    // The Entity must know its Table that it can be inserted into the Table.
    baseEntity.setParentTable(this);

    TABLE_VALIDATOR.assertCanInsertEntity(this, baseEntity);

    executeInsertEntity(entity);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isClosed() {
    return parentDatabase.isClosed();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return parentDatabase.isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isDeleted() {
    return false;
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
    return false;
  }

  /**
   * Adds the given column to the current {@link Table}.
   * 
   * @param column
   */
  void addColumn(final IColumn column) {
    memberColumns.addAtEnd(column);
  }

  /**
   * Closes the current {@link Table}.
   */
  void close() {
    for (final var e : getStoredEntitiesInLocalData()) {
      final var baseEntity = (AbstractBaseEntity) e;

      baseEntity.close();
    }
  }

  /**
   * @return the {@link DataAdapterAndSchemaReader} of the parent database of the
   *         current {@link Table}
   */
  DataAdapterAndSchemaReader getStoredMidDataDataAdapterAndSchemaReader() {
    return parentDatabase.getStoredMidDataAdapterAndSchemaReader();
  }

  /**
   * Loads the entity with the given id and adds it to the current {@link Table}
   * for the case that it is not added yet.
   * 
   * @param id
   */
  private void addEntityWithIdWhenIsNotAdded(final String id) {
    final var entity = EntityLoader.loadEntityById(this, id, getStoredMidDataDataAdapterAndSchemaReader());

    entitiesInLocalData.addAtEnd(entity);
  }

  /**
   * Inserts the given entity into the current {@link Table}.
   * 
   * @param entity
   */
  private void executeInsertEntity(final E entity) {
    entitiesInLocalData.addAtEnd(entity);

    ((AbstractBaseEntity) entity).noteInsertIntoDatabase();
  }

  /**
   * @param id
   * @return the entity with the given id of the current {@link Table} for the
   *         case that it is in the local data
   */
  private E getStoredEntityByIdWhenIsInLocalData(final String id) {
    return getStoredEntitiesInLocalData().getStoredFirst(e -> e.hasId(id));
  }

  /**
   * Creates an entity from the given loadedEntity and inserts it into the local
   * data of the current {@link Table} if it is not inserted yet.
   * 
   * @param loadedEntity
   */
  private void insertEntityFromGivenLoadedEntityDtoInLocalDataIfNotInserted(final EntityLoadingDto loadedEntity) {
    if (!TABLE_EXAMINER.containsEntityWithGivenIdInLocalData(this, loadedEntity.id())) {
      final var entity = ENTITY_CREATOR.createEmptyEntityForEntityType(getEntityType());
      final var baseEntity = (AbstractBaseEntity) entity;

      baseEntity.setParentTable(this);

      ENTITY_FILLER.fillUpEntityFromEntityLoadingDto(entity, loadedEntity);

      entitiesInLocalData.addAtEnd(entity);
    }
  }

  /**
   * Loads all entities of the current {@link Table} into its local data if they
   * are not loaded yet.
   */
  private void loadAllEntitiesInLocalDataIfNotLoaded() {
    if (!loadedAllEntitiesInLocalData()) {
      loadAllEntitiesInLocalDataWhenNotLoadedAll();
    }
  }

  /**
   * Loads all entities of the current {@link Table} into its local data for the
   * case that they are not loaded yet.
   */
  private void loadAllEntitiesInLocalDataWhenNotLoadedAll() {
    for (final var r : getStoredMidDataDataAdapterAndSchemaReader().loadEntities(getName())) {
      insertEntityFromGivenLoadedEntityDtoInLocalDataIfNotInserted(r);
    }

    loadedAllEntitiesInLocalData = true;
  }

  /**
   * @return true if the current {@link Table} has loaded all its entities into
   *         its local data, false otherwise
   */
  private boolean loadedAllEntitiesInLocalData() {
    return loadedAllEntitiesInLocalData;
  }
}
