/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.system.database.databaseobjectvalidator.StandardDatabaseObjectValidator;
import ch.nolix.system.objectdata.modelsearcher.DatabaseSearcher;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IDatabase;
import ch.nolix.systemapi.objectdata.model.IMultiBackReference;
import ch.nolix.systemapi.objectdata.model.IMultiBackReferenceEntry;
import ch.nolix.systemapi.objectdata.model.ITable;
import ch.nolix.systemapi.objectdata.structure.EntityCache;

/**
 * @author Silvan Wyss
 * @param <E> the type of the {@link Entity} a {@link MultiBackReferenceEntry}
 *            references back.
 */
public final class MultiBackReferenceEntry<E extends Entity> implements IMultiBackReferenceEntry<E> {
  private static final StandardDatabaseObjectValidator DATABASE_OBJECT_VALIDATOR = //
  new StandardDatabaseObjectValidator();

  private static final DatabaseSearcher DATABASE_SEARCHER = new DatabaseSearcher();

  private final IMultiBackReference<E> parentMultiBackReference;

  private DatabaseObjectState state;

  private EntityCache<E> backReferencedEntityCache;

  /**
   * Creates a new {@link MultiBackReferenceEntry} with the given
   * parentMultiBackReference, initialState and backReferencedEntity.
   * 
   * @param parentMultiBackReference
   * @param initialState
   * @param backReferencedEntity
   */
  private MultiBackReferenceEntry(
    final IMultiBackReference<E> parentMultiBackReference,
    final DatabaseObjectState initialState,
    final E backReferencedEntity) {
    Validator.assertThat(parentMultiBackReference).thatIsNamed("parent MultiBackReference").isNotNull();
    Validator.assertThat(initialState).thatIsNamed("initial state").isNotNull();
    Validator.assertThat(backReferencedEntity).thatIsNamed("back referenced entity").isNotNull();

    final var backReferencedEntityId = backReferencedEntity.getId();

    this.parentMultiBackReference = parentMultiBackReference;
    state = initialState;
    this.backReferencedEntityCache = new EntityCache<>(backReferencedEntityId, null, backReferencedEntity);
  }

  /**
   * Creates a new {@link MultiBackReferenceEntry} with the given
   * parentMultiBackReference, initialState, backReferencedEntityId and
   * backReferencedTableId.
   * 
   * @param parentMultiBackReference
   * @param initialState
   * @param backReferencedEntityId
   * @param backReferencedTableId
   */
  private MultiBackReferenceEntry(
    final IMultiBackReference<E> parentMultiBackReference,
    final DatabaseObjectState initialState,
    final String backReferencedEntityId,
    final String backReferencedTableId) {
    Validator.assertThat(parentMultiBackReference).thatIsNamed("parent MultiBackReference").isNotNull();
    Validator.assertThat(initialState).thatIsNamed("initial state").isNotNull();
    Validator.assertThat(backReferencedEntityId).thatIsNamed("back referenced entity id").isNotBlank();
    Validator.assertThat(backReferencedTableId).thatIsNamed("back referenced table id").isNotBlank();

    this.parentMultiBackReference = parentMultiBackReference;
    this.state = initialState;
    this.backReferencedEntityCache = new EntityCache<>(backReferencedEntityId, backReferencedTableId, null);
  }

  /**
   * @param multiBackReference
   * @param backReferencedEntityId
   * @param backReferencedTableId
   * @param <T>                    the type of the {@link Entity} the created
   *                               {@link MultiBackReferenceEntry} references back
   * @return a new loaded {@link MultiBackReferenceEntry} for the given
   *         multiBackReference, backReferencedEntityId and backReferencedTableId
   */
  public static <T extends Entity> MultiBackReferenceEntry<T> //
  createLoadedEntryForMultiBackReferenceAndBackReferencedEntityIdAndBackReferencedTableId(
    final IMultiBackReference<T> multiBackReference,
    final String backReferencedEntityId,
    final String backReferencedTableId) {
    return //
    new MultiBackReferenceEntry<>(
      multiBackReference,
      DatabaseObjectState.UNEDITED,
      backReferencedEntityId,
      backReferencedTableId);
  }

  /**
   * @param multiBackReference
   * @param backReferencedEntityId
   * @param backReferencedTableId
   * @param <T>                    the type of the {@link Entity} the created
   *                               {@link MultiBackReferenceEntry} references back
   * @return a new new {@link MultiBackReferenceEntry} for the given
   *         multiBackReference, backReferencedEntityId and backReferencedTableId
   */
  public static <T extends Entity> MultiBackReferenceEntry<T> //
  createNewEntryForMultiBackReferenceAndBackReferencedEntityIdAndBackReferencedTableId(
    final IMultiBackReference<T> multiBackReference,
    final String backReferencedEntityId,
    final String backReferencedTableId) {
    return //
    new MultiBackReferenceEntry<>(
      multiBackReference,
      DatabaseObjectState.NEW,
      backReferencedEntityId,
      backReferencedTableId);
  }

  /**
   * @param multiBackReference
   * @param backReferencedEntity
   * @param <T>                  the type of the given backReferencedEntity
   * @return a new new {@link MultiBackReferenceEntry} for the given
   *         multiBackReference and backReferencedEntity
   */
  public static <T extends Entity> MultiBackReferenceEntry<T> //
  createNewEntryForMultiBackReferenceAndBackReferencedEntity(
    final IMultiBackReference<T> multiBackReference,
    final T backReferencedEntity) {
    return //
    new MultiBackReferenceEntry<>(multiBackReference, DatabaseObjectState.NEW, backReferencedEntity);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToDatabase() {
    return getStoredParentMultiBackReference().belongsToDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToTable() {
    return getStoredParentMultiBackReference().belongsToTable();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getBackReferencedEntityId() {
    return backReferencedEntityCache.entityId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getBackReferencedTableId() {
    retrieveBackReferencedTableId();

    return backReferencedEntityCache.optionalTableId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DatabaseObjectState getState() {
    return //
    switch (getStoredParentMultiBackReference().getState()) {
      case NEW ->
        DatabaseObjectState.NEW;
      case DELETED ->
        DatabaseObjectState.DELETED;
      case CLOSED ->
        DatabaseObjectState.CLOSED;
      default ->
        state;
    };
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E getStoredBackReferencedEntity() {
    retrieveBackReferencedEntity();

    return backReferencedEntityCache.optionalEntity();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public ITable<E> getStoredBackReferencedTable() {
    // This part is not mandatory, but provides a better performance.
    final var backReferencedEntity = backReferencedEntityCache.optionalEntity();
    if (backReferencedEntity != null && backReferencedEntity.belongsToTable()) {
      return (ITable<E>) backReferencedEntity.getStoredParentTable();
    }

    if (belongsToDatabase()) {
      final var database = getStoredParentMultiBackReference().getStoredParentDatabase();

      return (ITable<E>) DATABASE_SEARCHER.getStoredTableById(database, getBackReferencedTableId());
    }

    final var database = backReferencedEntityCache.optionalEntity().getStoredParentDatabase();

    return (ITable<E>) DATABASE_SEARCHER.getStoredTableById(database, getBackReferencedTableId());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IDatabase getStoredParentDatabase() {
    return getStoredParentTable().getStoredParentDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IMultiBackReference<E> getStoredParentMultiBackReference() {
    return parentMultiBackReference;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITable<? extends Entity> getStoredParentTable() {
    return getStoredParentMultiBackReference().getStoredParentTable();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isClosed() {
    return getStoredParentMultiBackReference().isClosed();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return getStoredParentMultiBackReference().isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isDeleted() {
    return getStoredParentMultiBackReference().isDeleted();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEdited() {
    return false;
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
   * Sets the current {@link MultiBackReferenceEntry} as deleted.
   * 
   * @throws RuntimeException if the current {@link MultiBackReferenceEntry} is
   *                          not loaded
   */
  void setDeleted() {
    DATABASE_OBJECT_VALIDATOR.assertIsLoaded(this);

    state = DatabaseObjectState.DELETED;
  }

  /**
   * Retrieves the back referenced entity of the current
   * {@link MultiBackReferenceEntry} and caches it.
   */
  private void retrieveBackReferencedEntity() {
    var backReferencedEntity = backReferencedEntityCache.optionalEntity();

    if (backReferencedEntity == null) {
      final var backReferencedEntityId = backReferencedEntityCache.entityId();
      final var backReferencedTableId = backReferencedEntityCache.optionalTableId();
      backReferencedEntity = getStoredBackReferencedTable().getStoredEntityById(backReferencedEntityId);

      backReferencedEntityCache = //
      new EntityCache<>(backReferencedEntityId, backReferencedTableId, backReferencedEntity);
    }
  }

  /**
   * Retrieves the id of the table of the back referenced entity of the current
   * {@link MultiBackReferenceEntry} and caches it.
   */
  private void retrieveBackReferencedTableId() {
    var backReferencedTableId = backReferencedEntityCache.optionalTableId();

    if (backReferencedTableId == null) {
      final var backReferencedEntityId = backReferencedEntityCache.entityId();
      final var backReferencedEntity = backReferencedEntityCache.optionalEntity();
      backReferencedTableId = backReferencedEntity.getStoredParentTable().getId();

      backReferencedEntityCache = //
      new EntityCache<>(backReferencedEntityId, backReferencedTableId, backReferencedEntity);
    }
  }
}
