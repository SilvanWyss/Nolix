/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import java.util.Optional;

import ch.nolix.base.datastructure.extendediterableview.ExtendedIterableView;
import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.system.objectdata.entitytool.TableNameExtractor;
import ch.nolix.system.objectdata.fieldexaminer.FieldExaminer;
import ch.nolix.system.objectdata.fieldvalidator.ReferenceValidator;
import ch.nolix.system.objectdata.modelsearcher.DatabaseSearcher;
import ch.nolix.system.objectdata.modelsearcher.EntitySearcher;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.objectdata.model.BaseBackReference;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.Field;
import ch.nolix.systemapi.objectdata.model.IReference;
import ch.nolix.systemapi.objectdata.model.ITable;
import ch.nolix.systemapi.objectdata.structure.EntityCache;

/**
 * @author Silvan Wyss
 * @param <E> the type of the {@link Entity} a {@link Reference} references
 */
public final class Reference<E extends Entity> extends AbstractBaseReference<E> implements IReference<E> {
  private static final DatabaseSearcher DATABASE_SEARCHER = new DatabaseSearcher();

  private static final TableNameExtractor TABLE_NAME_EXTRACTOR = new TableNameExtractor();

  private static final EntitySearcher ENTITY_SEARCHER = new EntitySearcher();

  private static final FieldExaminer FIELD_EXAMINER = new FieldExaminer();

  private static final ReferenceValidator REFERENCE_VALIDATOR = new ReferenceValidator();

  private EntityCache<E> optionalReferencedEntityCache;

  /**
   * Creates a new {@link Reference} with the given referenceableTableNames.
   * 
   * @param referenceableTableNames
   */
  private Reference(final ExtendedIterable<String> referenceableTableNames) {
    super(referenceableTableNames);
  }

  /**
   * @param entityTypes
   * @param <T>         the type of the {@link Entity}s the created
   *                    {@link Reference} can reference
   * @return a new {@link Reference} that can reference {@link Entity}s of the
   *         given entityTypes
   */
  @SafeVarargs
  public static <T extends Entity> Reference<T> forEntityTypes(
    final Class<? extends T>... entityTypes) {
    final var entityTypesView = ExtendedIterableView.forArray(entityTypes);
    final var referenceableTableNamesView = entityTypesView.getViewOf(TABLE_NAME_EXTRACTOR::getTableNameOfEntityType);

    return new Reference<>(referenceableTableNamesView);
  }

  /**
   * @param entityTypes
   * @param <T>         the type of the {@link Entity}s the created
   *                    {@link Reference} can reference
   * @return a new {@link Reference} that can reference {@link Entity}s of the
   *         given entityTypes
   */
  public static <T extends Entity> Reference<T> forEntityTypes(
    final ExtendedIterable<Class<? extends T>> entityTypes) {
    final var referenceableTableNamesView = entityTypes.getViewOf(TABLE_NAME_EXTRACTOR::getTableNameOfEntityType);

    return new Reference<>(referenceableTableNamesView);
  }

  /**
   * @param referenceableTableNames
   * @param <T>                     the type of the {@link Entity}s the created
   *                                {@link Reference} can reference
   * @return a new {@link Reference} that can reference {@link Entity}s of the
   *         {@link ITable}s with the given referenceableTableNames
   */
  public static <T extends Entity> Reference<T> forReferenceableTableNames(
    final ExtendedIterable<String> referenceableTableNames) {
    return new Reference<>(referenceableTableNames);
  }

  /**
   * @param referenceableTableNames
   * @param <T>                     the type of the {@link Entity}s the created
   *                                {@link Reference} can reference
   * @return a new {@link Reference} that can reference {@link Entity}s of the
   *         {@link ITable}s with the given referenceableTableNames
   */
  public static <T extends Entity> Reference<T> forReferenceableTableNames(final String... referenceableTableNames) {
    final var referenceableTableNamesView = ExtendedIterableView.forArray(referenceableTableNames);

    return new Reference<>(referenceableTableNamesView);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getReferencedEntityId() {
    REFERENCE_VALIDATOR.assertIsNotEmpty(this);

    return optionalReferencedEntityCache.entityId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getReferencedTableId() {
    retrieveReferencedTableId();

    return optionalReferencedEntityCache.optionalTableId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getReferencedTableName() {
    REFERENCE_VALIDATOR.assertIsNotEmpty(this);

    final var referencedEntity = optionalReferencedEntityCache.optionalEntity();

    if (referencedEntity != null) {
      return referencedEntity.getParentTableName();
    }

    return getStoredReferencedTable().getName();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<BaseBackReference> getStoredBaseBackReferencesWhoReferencesBackThis() {
    if (isEmpty()) {
      return ImmutableList.createEmpty();
    }

    final var fields = getStoredReferencedEntity().getStoredFields();
    final var abstractBackReferenceContainer = fields.getOptionalStoredFirst(f -> f.referencesBackField(this));

    if (abstractBackReferenceContainer.isPresent()) {
      final var abstractBackReference = (BaseBackReference) abstractBackReferenceContainer.get();

      return ImmutableList.withElements(abstractBackReference);
    }

    return ImmutableList.createEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E getStoredReferencedEntity() {
    retrieveReferencedEntity();

    return optionalReferencedEntityCache.optionalEntity();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public ITable<E> getStoredReferencedTable() {
    // This part is not mandatory, but provides a better performance.
    final var referencedEntity = optionalReferencedEntityCache.optionalEntity();
    if (referencedEntity != null && referencedEntity.belongsToTable()) {
      return (ITable<E>) referencedEntity.getStoredParentTable();
    }

    if (belongsToDatabase()) {
      return (ITable<E>) DATABASE_SEARCHER.getStoredTableById(getStoredParentDatabase(), getReferencedTableId());
    }

    final var database = optionalReferencedEntityCache.optionalEntity().getStoredParentDatabase();

    return (ITable<E>) DATABASE_SEARCHER.getStoredTableById(database, getReferencedTableId());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FieldType getType() {
    return FieldType.REFERENCE;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return optionalReferencedEntityCache == null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isMandatory() {
    return true;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesEntity(final Entity entity) {
    return //
    containsAny()
    && entity != null
    && getReferencedEntityId().equals(entity.getId());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesUninsertedEntity() {
    return //
    containsAny()
    && !getStoredReferencedEntity().belongsToTable();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public void setEntity(final Object entity) {
    setCastedEntity((E) entity);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setEntityById(final String id) {
    final var entity = getStoredReferencedTable().getStoredEntityById(id);

    setEntity(entity);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteInsertIntoDatabase() {
    if (containsAny()) {
      final var id = optionalReferencedEntityCache.entityId();
      final var entity = optionalReferencedEntityCache.optionalEntity();
      final var tableName = entity.getParentTableName();

      final var tableId = //
      getStoredParentEntity()
        .getStoredParentDatabase()
        .getStoredTableByName(tableName)
        .getId();

      optionalReferencedEntityCache = new EntityCache<>(id, tableId, entity);
      updateProbableBackReferenceForSetOrAddedEntity(getStoredReferencedEntity());
    }
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  void setNullableValue(final Object optionalValue, final String optionalAdditionalValue) {
    optionalReferencedEntityCache = //
    ReferenceHelper.createEntityCacheFromIdAndTableId(optionalValue, optionalAdditionalValue);
  }

  /**
   * Clears the current {@link Reference} if it contains any entity.
   */
  private void clear() {
    if (containsAny()) {
      clearWhenContainsAny();
    }
  }

  /**
   * Clears the current {@link Reference} for the case that it contains any
   * entity.
   */
  private void clearWhenContainsAny() {
    updateProbableBackReferencingFieldForClear();

    updateStateForClear();

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * @param entity
   * @return the field of the given entity that has the same name as the current
   *         {@link Reference} and is back referenced, if there is one, an empty
   *         {@link Optional} otherwise
   */
  private Optional<? extends Field> getOptionalPendantReferencingFieldToEntity(final E entity) {
    return //
    ENTITY_SEARCHER
      .getStoredFieldsWhoAreBackReferencedFromEntity(entity)
      .getOptionalStoredFirst(rp -> rp.hasName(getName()));
  }

  /**
   * Inserts the given entity into the database of the parent entity of the
   * current {@link Reference} if this is possible.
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
   * Retrieves the referenced entity of the current {@link Reference} and caches
   * it.
   * 
   * @throws RuntimeException if the current {@link Reference} is empty
   */
  private void retrieveReferencedEntity() {
    REFERENCE_VALIDATOR.assertIsNotEmpty(this);

    var referencedEntity = optionalReferencedEntityCache.optionalEntity();

    if (referencedEntity == null) {
      final var referencedEntityId = optionalReferencedEntityCache.entityId();
      final var referencedTableId = optionalReferencedEntityCache.optionalTableId();
      referencedEntity = getStoredReferencedTable().getStoredEntityById(referencedEntityId);

      optionalReferencedEntityCache = new EntityCache<>(referencedEntityId, referencedTableId, referencedEntity);
    }
  }

  /**
   * Retrieves the id of the table of the referenced entity of the current
   * {@link Reference} and caches it.
   * 
   * @throws RuntimeException if the current {@link Reference} is empty
   */
  private void retrieveReferencedTableId() {
    REFERENCE_VALIDATOR.assertIsNotEmpty(this);

    var referencedTableId = optionalReferencedEntityCache.optionalTableId();

    if (referencedTableId == null) {
      final var referencedEntityId = optionalReferencedEntityCache.entityId();
      final var referencedEntity = optionalReferencedEntityCache.optionalEntity();
      final var referencedTable = referencedEntity.getStoredParentTable();
      referencedTableId = referencedTable.getId();

      optionalReferencedEntityCache = new EntityCache<>(referencedEntityId, referencedTableId, referencedEntity);
    }
  }

  /**
   * Sets the given entity to the current {@link Reference}.
   * 
   * @param entity
   * @throws RuntimeException if the current {@link Reference} cannot set the
   *                          given entity
   */
  private void setCastedEntity(final E entity) {
    REFERENCE_VALIDATOR.assertCanSetEntity(this, entity);

    updatePropableBackReferencingFieldOfEntityForClear(entity);

    clear();

    updateStateForSetEntity(entity);

    updatePotentialBaseBackReferenceOfEntityForSetEntity(entity);

    insertEntityIntoDatabaseIfPossible(entity);

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * Updates the potential base back reference of the given entity that
   * references back the current {@link Reference}.
   * 
   * @param entity
   */
  private void updatePotentialBaseBackReferenceOfEntityForSetEntity(final E entity) {
    BaseReferenceUpdater.ofBaseReferenceUpdatePotentialBaseBackReferenceForAddOrSetEntity(this, entity);
  }

  /**
   * Updates the base back references that reference back the current
   * {@link Reference} for a clear.
   */
  private void updateProbableBackReferencingFieldForClear() {
    final var backReferencedEntityId = getStoredParentEntity().getId();

    for (final var b : getStoredBaseBackReferencesWhoReferencesBackThis()) {
      BaseBackReferenceUpdater.updateBaseBackReferenceForClearBaseReference(b, backReferencedEntityId);
    }
  }

  /**
   * Clears the probable pendant referencing field of the given entity.
   * 
   * @param entity
   */
  private void updatePropableBackReferencingFieldOfEntityForClear(final E entity) {
    for (final var b : getStoredBaseBackReferencesWhoReferencesBackThis()) {
      if (FIELD_EXAMINER.isForSingleContent(b)) {
        final var pendantReferencingField = getOptionalPendantReferencingFieldToEntity(entity);

        if (pendantReferencingField.isPresent()) {
          final var reference = (Reference<?>) pendantReferencingField.get();
          reference.clear();
        }
      }
    }
  }

  /**
   * Removes the referenced entity from the current {@link Reference}.
   */
  private void updateStateForClear() {
    optionalReferencedEntityCache = null;
  }

  /**
   * Sets the given entity as referenced entity to the current
   * {@link Reference}.
   * 
   * @param entity
   */
  private void updateStateForSetEntity(final E entity) {
    final var id = entity.getId();

    optionalReferencedEntityCache = new EntityCache<>(id, null, entity);
  }
}
