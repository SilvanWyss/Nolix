/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import java.util.Optional;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.system.database.databaseobjectvalidator.StandardDatabaseObjectValidator;
import ch.nolix.system.objectdata.modelsearcher.DatabaseSearcher;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.Field;
import ch.nolix.systemapi.objectdata.model.IDatabase;
import ch.nolix.systemapi.objectdata.model.IMultiReference;
import ch.nolix.systemapi.objectdata.model.IMultiReferenceEntry;
import ch.nolix.systemapi.objectdata.model.ITable;
import ch.nolix.systemapi.objectdata.structure.EntityCache;

final class MultiReferenceEntry<E extends Entity> implements IMultiReferenceEntry<E> {
  private static final DatabaseSearcher DATABASE_SEARCHER = new DatabaseSearcher();

  private static final StandardDatabaseObjectValidator DATABASE_OBJECT_VALIDATOR = //
  new StandardDatabaseObjectValidator();

  private final IMultiReference<E> parentMultiReference;

  private DatabaseObjectState state;

  private EntityCache<E> referencedEntityCache;

  /**
   * Creates a new {@link MultiReferenceEntry} with the given
   * parentMultiReference, initialState and referencedEntity.
   * 
   * @param parentMultiReference
   * @param initialState
   * @param referencedEntity
   */
  private MultiReferenceEntry(
    final IMultiReference<E> parentMultiReference,
    final DatabaseObjectState initialState,
    final E referencedEntity) {
    Validator.assertThat(parentMultiReference).thatIsNamed("parent MultiReference").isNotNull();
    Validator.assertThat(initialState).thatIsNamed("initial state").isNotNull();
    Validator.assertThat(referencedEntity).thatIsNamed("referenced entity").isNotNull();

    final var referencedEntityId = referencedEntity.getId();

    this.parentMultiReference = parentMultiReference;
    this.state = initialState;
    this.referencedEntityCache = new EntityCache<>(referencedEntityId, null, referencedEntity);
  }

  /**
   * Creates a new {@link MultiReferenceEntry} with the given
   * parentMultiReference, initialState, referencedEntityId and
   * referencedTableId.
   * 
   * @param parentMultiReference
   * @param initialState
   * @param referencedEntityId
   * @param referencedTableId
   */
  private MultiReferenceEntry(
    final IMultiReference<E> parentMultiReference,
    final DatabaseObjectState initialState,
    final String referencedEntityId,
    final String referencedTableId) {
    Validator.assertThat(parentMultiReference).thatIsNamed("parent MultiReference").isNotNull();
    Validator.assertThat(initialState).thatIsNamed("initial state").isNotNull();
    Validator.assertThat(referencedEntityId).thatIsNamed("referenced entity id").isNotBlank();
    Validator.assertThat(referencedTableId).thatIsNamed("referenced table id").isNotBlank();

    this.parentMultiReference = parentMultiReference;
    this.state = initialState;
    this.referencedEntityCache = new EntityCache<>(referencedEntityId, referencedTableId, null);
  }

  /**
   * @param multiReference
   * @param referencedEntityId
   * @param referencedTableId
   * @param <T>                the type of the {@link Entity} the created
   *                           {@link MultiReferenceEntry} references
   * @return a new loaded {@link MultiReferenceEntry} for the given
   *         multiReference, referencedEntityId and referencedTableId
   */
  public static <T extends Entity> MultiReferenceEntry<T> //
  createLoadedEntryForMultiReferenceAndReferencedEntityIdAndReferencedTableId(
    final IMultiReference<T> multiReference,
    final String referencedEntityId,
    final String referencedTableId) {
    return //
    new MultiReferenceEntry<>(
      multiReference,
      DatabaseObjectState.UNEDITED,
      referencedEntityId,
      referencedTableId);
  }

  /**
   * @param multiReference
   * @param referencedEntity
   * @param <T>              the type of the given referencedEntity
   * @return a new new {@link MultiReferenceEntry} for the given multiReference
   *         and referencedEntity
   */
  public static <T extends Entity> MultiReferenceEntry<T> createNewEntryForMultiReferenceAndReferencedEntity(
    final IMultiReference<T> multiReference,
    final T referencedEntity) {
    return new MultiReferenceEntry<>(multiReference, DatabaseObjectState.NEW, referencedEntity);
  }

  /**
   * @param multiReference
   * @param referencedEntityId
   * @param referencedTableId
   * @param <T>                the type of the {@link Entity} the created
   *                           {@link MultiReferenceEntry} references
   * @return a new new {@link MultiReferenceEntry} for the given multiReference,
   *         referencedEntityId and referencedTableId
   */
  public static <T extends Entity> MultiReferenceEntry<T> //
  createNewEntryForMultiReferenceAndReferencedEntityIdAndReferencedTableId(
    final IMultiReference<T> multiReference,
    final String referencedEntityId,
    final String referencedTableId) {
    return new MultiReferenceEntry<>(multiReference, DatabaseObjectState.NEW, referencedEntityId, referencedTableId);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToDatabase() {
    return getStoredParentMultiReference().belongsToDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean belongsToTable() {
    return getStoredParentMultiReference().belongsToTable();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Optional<? extends Field> getOptionalStoredBaseBackReferenceWhoReferencesBackTheParentMultiReferenceOfThis() {
    return //
    getStoredReferencedEntity()
      .getStoredFields()
      .getOptionalStoredFirst(p -> p.referencesBackField(getStoredParentMultiReference()));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getReferencedEntityId() {
    return referencedEntityCache.entityId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getReferencedTableId() {
    retrieveReferencedTableId();

    return referencedEntityCache.optionalTableId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getReferencedTableName() {
    final var referencedEntity = referencedEntityCache.optionalEntity();

    if (referencedEntity != null) {
      return referencedEntity.getParentTableName();
    }

    return getStoredReferencedTable().getName();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DatabaseObjectState getState() {

    updateStateFromParentMultiReference();

    return state;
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
  public IMultiReference<E> getStoredParentMultiReference() {
    return parentMultiReference;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITable<? extends Entity> getStoredParentTable() {
    return getStoredParentMultiReference().getStoredParentTable();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E getStoredReferencedEntity() {

    retrieveReferencedEntity();

    return referencedEntityCache.optionalEntity();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public ITable<E> getStoredReferencedTable() {
    // This part is not mandatory, but provides a better performance.
    final var referencedEntity = referencedEntityCache.optionalEntity();
    if (referencedEntity != null && referencedEntity.belongsToTable()) {
      return (ITable<E>) referencedEntity.getStoredParentTable();
    }

    if (belongsToDatabase()) {
      final var database = getStoredParentMultiReference().getStoredParentDatabase();

      return (ITable<E>) DATABASE_SEARCHER.getStoredTableById(database, getReferencedTableId());
    }

    final var database = referencedEntityCache.optionalEntity().getStoredParentDatabase();

    return (ITable<E>) DATABASE_SEARCHER.getStoredTableById(database, getReferencedTableId());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isClosed() {
    return getStoredParentMultiReference().isClosed();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return getStoredParentMultiReference().isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isDeleted() {
    return getStoredParentMultiReference().isDeleted();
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
   * Sets the current {@link MultiReferenceEntry} as deleted.
   * 
   * @throws RuntimeException if the current {@link MultiReferenceEntry} is not
   *                          loaded
   */
  void setDeleted() {
    DATABASE_OBJECT_VALIDATOR.assertIsLoaded(this);

    state = DatabaseObjectState.DELETED;
  }

  /**
   * Retrieves the referenced entity of the current {@link MultiReferenceEntry}
   * and caches it.
   */
  private void retrieveReferencedEntity() {
    var referencedEntity = referencedEntityCache.optionalEntity();

    if (referencedEntity == null) {
      final var referencedEntityId = referencedEntityCache.entityId();
      final var referencedTableId = referencedEntityCache.optionalTableId();
      referencedEntity = getStoredReferencedTable().getStoredEntityById(referencedEntityId);

      referencedEntityCache = new EntityCache<>(referencedEntityId, referencedTableId, referencedEntity);
    }
  }

  /**
   * Retrieves the id of the table of the referenced entity of the current
   * {@link MultiReferenceEntry} and caches it.
   */
  private void retrieveReferencedTableId() {
    var referencedTableId = referencedEntityCache.optionalTableId();

    if (referencedTableId == null) {
      final var referencedEntityId = referencedEntityCache.entityId();
      final var referencedEntity = referencedEntityCache.optionalEntity();
      referencedTableId = referencedEntity.getStoredParentTable().getId();

      referencedEntityCache = new EntityCache<>(referencedEntityId, referencedTableId, referencedEntity);
    }
  }

  /**
   * Updates the state of the current {@link MultiReferenceEntry} according to
   * the state of its parent multi reference.
   */
  private void updateStateFromParentMultiReference() {
    state = //
    switch (getStoredParentMultiReference().getState()) {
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
}
