/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import java.util.Iterator;
import java.util.function.Predicate;

import ch.nolix.base.datastructure.extendediterableview.ExtendedIterableView;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.system.database.databaseobjectexaminer.DatabaseObjectExaminer;
import ch.nolix.system.objectdata.entitytool.TableNameExtractor;
import ch.nolix.system.objectdata.fieldexaminer.FieldExaminer;
import ch.nolix.system.objectdata.fieldvalidator.MultiReferenceValidator;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.objectdata.model.BaseBackReference;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IMultiReference;
import ch.nolix.systemapi.objectdata.model.IMultiReferenceEntry;

/**
 * @author Silvan Wyss
 * @param <E> the type of the {@link Entity}s a {@link MultiReference} can
 *            reference.
 */
public final class MultiReference<E extends Entity> extends AbstractBaseReference<E> implements IMultiReference<E> {
  private static final DatabaseObjectExaminer DATABASE_OBJECT_EXAMINER = new DatabaseObjectExaminer();

  private static final TableNameExtractor TABLE_NAME_EXTRACTOR = new TableNameExtractor();

  private static final MultiReferenceValidator MULTI_REFERENCE_VALIDATOR = new MultiReferenceValidator();

  private static final FieldExaminer FIELD_EXAMINER = new FieldExaminer();

  private boolean loadedAllPersistedReferencedEntityIds;

  private final LinkedList<MultiReferenceEntry<E>> localEntries = LinkedList.createEmpty();

  /**
   * Creates a new {@link MultiReference} with the given referenceableTableNames.
   * 
   * @param referenceableTableNames
   */
  private MultiReference(final ExtendedIterable<String> referenceableTableNames) {
    super(referenceableTableNames);
  }

  /**
   * @param entityTypes
   * @param <T>         the type of the {@link Entity}s the created
   *                    {@link MultiReference} can reference
   * @return a new {@link MultiReference} that can reference {@link Entity}s of
   *         the given entityTypes
   */
  @SafeVarargs
  public static <T extends Entity> MultiReference<T> forEntityTypes(
    final Class<? extends T>... entityTypes) {
    final var entityTypesView = ExtendedIterableView.forArray(entityTypes);
    final var referenceableTableNamesView = entityTypesView.getViewOf(TABLE_NAME_EXTRACTOR::getTableNameOfEntityType);

    return new MultiReference<>(referenceableTableNamesView);
  }

  /**
   * @param entityTypes
   * @param <T>         the type of the {@link Entity}s the created
   *                    {@link MultiReference} can reference
   * @return a new {@link MultiReference} that can reference {@link Entity}s of
   *         the given entityTypes
   */
  public static <T extends Entity> MultiReference<T> forEntityTypes(
    final ExtendedIterable<Class<? extends T>> entityTypes) {
    final var referenceableTableNamesView = entityTypes.getViewOf(TABLE_NAME_EXTRACTOR::getTableNameOfEntityType);

    return new MultiReference<>(referenceableTableNamesView);
  }

  /**
   * @param referenceableTableNames
   * @param <T>                     the type of the {@link Entity}s the created
   *                                {@link MultiReference} can reference
   * @return a new {@link MultiReference} that can reference {@link Entity}s of
   *         the ITables with the given referenceableTableNames
   */
  public static <T extends Entity> MultiReference<T> forReferenceableTableNames(
    final ExtendedIterable<String> referenceableTableNames) {
    return new MultiReference<>(referenceableTableNames);
  }

  /**
   * @param referenceableTableNames
   * @param <T>                     the type of the {@link Entity}s the created
   *                                {@link MultiReference} can reference
   * @return a new {@link MultiReference} that can reference {@link Entity}s of
   *         the ITables with the given referenceableTableNames
   */
  public static <T extends Entity> MultiReference<T> forReferenceableTableNames(
    final String... referenceableTableNames) {
    final var referenceableTableNamesView = ExtendedIterableView.forArray(referenceableTableNames);

    return new MultiReference<>(referenceableTableNamesView);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public void addEntity(final Object entity) {
    addCastedEntity((E) entity);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clear() {
    getAllStoredReferencedEntities().forEach(this::removeEntity);

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<String> getAllReferencedEntityIds() {
    updateStateLoadingAllPersistedReferencedEntityIdsIfNotLoaded();

    return //
    localEntries
      .getViewOfStoredSelected(DATABASE_OBJECT_EXAMINER::isNewOrLoadedOrEdited)
      .to(IMultiReferenceEntry::getReferencedEntityId);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<E> getAllStoredReferencedEntities() {
    updateStateLoadingAllPersistedReferencedEntityIdsIfNotLoaded();

    return //
    localEntries
      .getViewOfStoredSelected(DATABASE_OBJECT_EXAMINER::isNewOrLoadedOrEdited)
      .to(IMultiReferenceEntry::getStoredReferencedEntity);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<BaseBackReference> getStoredBaseBackReferencesWhoReferencesBackThis() {
    final ILinkedList<BaseBackReference> abstractBackReferences = LinkedList.createEmpty();

    for (final var e : getAllStoredReferencedEntities()) {
      final var fields = e.getStoredFields();

      final var abstractBackReferenceContainer = fields.getOptionalStoredFirst(f -> f.referencesBackField(this));

      if (abstractBackReferenceContainer.isPresent()) {
        final var abstractBackReference = (BaseBackReference) abstractBackReferenceContainer.get();

        abstractBackReferences.addAtEnd(abstractBackReference);
      }
    }

    return abstractBackReferences;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<? extends IMultiReferenceEntry<E>> getStoredNewAndDeletedEntries() {
    return localEntries.getStoredSelected(DATABASE_OBJECT_EXAMINER::isNewOrDeleted);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FieldType getType() {
    return FieldType.MULTI_REFERENCE;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return getAllReferencedEntityIds().isEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isMandatory() {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Iterator<E> iterator() {
    return getAllStoredReferencedEntities().iterator();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean loadedAllPersistedReferencedEntityIds() {
    return loadedAllPersistedReferencedEntityIds;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesEntity(final Entity entity) {
    if (entity == null) {
      return false;
    }

    return getAllReferencedEntityIds().containsEqual(entity.getId());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesUninsertedEntity() {
    return getAllStoredReferencedEntities().containsMatching(e -> !e.belongsToTable());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public void removeEntity(final Object entity) {
    removeCastedEntity((E) entity);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeFirstEntity(final Predicate<E> selector) {
    final var entity = getAllStoredReferencedEntities().getOptionalStoredFirst(selector);

    entity.ifPresent(this::removeEntity);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteInsertIntoDatabase() {
    if (containsAny()) {
      for (final var e : getAllStoredReferencedEntities()) {
        updateProbableBackReferenceForSetOrAddedEntity(e);
      }
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  void setNullableValue(final Object optionalValue, final String optionalAdditionalValue) {
    // Does nothing.
  }

  /**
   * Adds the given entity to the current {@link MultiReference}.
   * 
   * @param entity
   * @throws RuntimeException if the current {@link MultiReference} cannot add the
   *                          given entity
   */
  private void addCastedEntity(final E entity) {
    assertCanAddEntity(entity);

    updateStateAddingEntity(entity);

    updatePotentialBaseBackReferenceOfEntityForAddEntity(entity);

    insertEntityIntoDatabaseIfPossible(entity);

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * @param entity
   * @throws RuntimeException if the current {@link MultiReference} cannot add the
   *                          given entity
   */
  private void assertCanAddEntity(final E entity) {
    MULTI_REFERENCE_VALIDATOR.assertCanAddEntity(this, entity);
  }

  /**
   * Inserts the given entity into the database of the parent entity of the
   * current {@link MultiReference} if this is possible.
   * 
   * @param entity
   */
  private void insertEntityIntoDatabaseIfPossible(final E entity) {
    if (belongsToEntity()
    && getStoredParentEntity().belongsToTable()
    && entity.getState() == DatabaseObjectState.NEW
    && !entity.belongsToTable()) {
      getStoredParentEntity().getStoredParentDatabase().insertEntity(entity);
    }
  }

  /**
   * @return all persisted entries of the current {@link MultiReference}
   */
  private ExtendedIterable<MultiReferenceEntry<E>> loadAllPersistedReferencedEntityIds() {
    return //
    getStoredDataAndSchemaAdapter().loadMultiReferenceEntries(
      getStoredParentEntity().getStoredParentTable().getName(),
      getStoredParentEntity().getId(),
      getName())
      .to(e -> //
      MultiReferenceEntry.createLoadedEntryForMultiReferenceAndReferencedEntityIdAndReferencedTableId(
        this,
        e.referencedEntityId(),
        e.referencedEntityTableId()));
  }

  /**
   * @return true if the current {@link MultiReference} needs to load all
   *         persisted referenced entity ids, false otherwise
   */
  private boolean needsToLoadAllPersistedReferencedEntityIds() {
    return //
    !loadedAllPersistedReferencedEntityIds()
    && FIELD_EXAMINER.belongsToLoadedEntity(this);
  }

  /**
   * Removes the given entity from the current {@link MultiReference}.
   * 
   * @param entity
   * @throws RuntimeException if the current {@link MultiReference} cannot remove
   *                          the given entity
   */
  private void removeCastedEntity(final E entity) {
    MULTI_REFERENCE_VALIDATOR.assertCanRemoveEntity(this, entity);

    updateStateLoadingAllPersistedReferencedEntityIdsIfNotLoaded();

    localEntries.getStoredFirst(le -> le.getReferencedEntityId().equals(entity.getId())).setDeleted();

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * Updates the potential base back reference of the given entity that references
   * back the current {@link MultiReference}.
   * 
   * @param entity
   */
  private void updatePotentialBaseBackReferenceOfEntityForAddEntity(final E entity) {
    BaseReferenceUpdater.ofBaseReferenceUpdatePotentialBaseBackReferenceForAddOrSetEntity(this, entity);
  }

  /**
   * Adds a new entry for the given entity to the local entries of the current
   * {@link MultiReference}.
   * 
   * @param entity
   */
  private void updateStateAddingEntity(final E entity) {
    MultiReferenceEntry<E> multiReferenceEntry;

    if (entity.belongsToTable()) {
      multiReferenceEntry = //
      MultiReferenceEntry.createNewEntryForMultiReferenceAndReferencedEntityIdAndReferencedTableId(
        this,
        entity.getId(),
        entity.getStoredParentTable().getId());
    } else {
      multiReferenceEntry = //
      MultiReferenceEntry.createNewEntryForMultiReferenceAndReferencedEntity(this, entity);
    }

    localEntries.addAtEnd(multiReferenceEntry);
  }

  /**
   * Loads all persisted entries of the current {@link MultiReference} and adds
   * them to its local entries.
   */
  private void updateStateLoadingAllPersistedReferencedEntityIds() {
    loadedAllPersistedReferencedEntityIds = true;

    localEntries.addAtEnd(loadAllPersistedReferencedEntityIds());
  }

  /**
   * Loads all persisted entries of the current {@link MultiReference} if they are
   * not loaded yet.
   */
  private void updateStateLoadingAllPersistedReferencedEntityIdsIfNotLoaded() {
    if (needsToLoadAllPersistedReferencedEntityIds()) {
      updateStateLoadingAllPersistedReferencedEntityIds();
    }
  }
}
