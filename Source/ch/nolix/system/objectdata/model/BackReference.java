/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.datastructure.extendediterableview.ExtendedIterableView;
import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.objectdata.entitytool.TableNameExtractor;
import ch.nolix.system.objectdata.fieldvalidator.StandardFieldValidator;
import ch.nolix.system.objectdata.modelsearcher.DatabaseSearcher;
import ch.nolix.system.objectdata.modelsearcher.EntitySearcher;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.objectdata.model.BaseReference;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.Field;
import ch.nolix.systemapi.objectdata.model.IBackReference;
import ch.nolix.systemapi.objectdata.model.ITable;
import ch.nolix.systemapi.objectdata.structure.EntityCache;

/**
 * @author Silvan Wyss
 * @param <E> the type of the {@link Entity} a {@link BackReference} references
 *            back
 */
public final class BackReference<E extends Entity> extends AbstractBaseBackReference implements IBackReference<E> {
  private static final DatabaseSearcher DATABASE_SEARCHER = new DatabaseSearcher();

  private static final TableNameExtractor TABLE_NAME_EXTRACTOR = new TableNameExtractor();

  private static final EntitySearcher ENTITY_SEARCHER = new EntitySearcher();

  private static final StandardFieldValidator FIELD_VALIDATOR = new StandardFieldValidator();

  private EntityCache<E> optionalBackReferencedEntityCache;

  /**
   * Creates a new {@link BackReference} with the given
   * backReferenceableTableNames and backReferencedFieldName.
   * 
   * @param backReferenceableTableNames
   * @param backReferencedFieldName
   */
  private BackReference(
    final ExtendedIterable<String> backReferenceableTableNames,
    final String backReferencedFieldName) {
    super(backReferenceableTableNames, backReferencedFieldName);
  }

  /**
   * @param backReferencedFieldName
   * @param backReferenceableEntityTypes
   * @param <T>                          the type of the {@link Entity}s the
   *                                     created {@link BackReference} can
   *                                     reference back
   * @return a new {@link BackReference} that can reference back the
   *         {@link Field}s with the given backReferencedFieldName of the
   *         {@link Entity}s of the given backReferenceableEntityTypes
   */
  @SafeVarargs
  public static <T extends Entity> BackReference<T> forBackReferencedFieldNameAndBackReferenceableEntityTypes(
    final String backReferencedFieldName,
    final Class<T>... backReferenceableEntityTypes) {
    final var backReferenceableEntityTypesContainerView = ExtendedIterableView.forArray(backReferenceableEntityTypes);
    final var backReferenceableTableNamesView = //
    backReferenceableEntityTypesContainerView.getViewOf(TABLE_NAME_EXTRACTOR::getTableNameOfEntityType);

    return new BackReference<>(backReferenceableTableNamesView, backReferencedFieldName);
  }

  /**
   * @param backReferencedFieldName
   * @param backReferenceableEntityTypes
   * @param <T>                          the type of the {@link Entity}s the
   *                                     created {@link BackReference} can
   *                                     reference back
   * @return a new {@link BackReference} that can reference back the
   *         {@link Field}s with the given backReferencedFieldName of the
   *         {@link Entity}s of the given backReferenceableEntityTypes
   */
  public static <T extends Entity> BackReference<T> forBackReferencedFieldNameAndBackReferenceableEntityTypes(
    final String backReferencedFieldName,
    final ExtendedIterable<Class<? extends T>> backReferenceableEntityTypes) {
    final var backReferenceableTableNamesView = //
    backReferenceableEntityTypes.getViewOf(TABLE_NAME_EXTRACTOR::getTableNameOfEntityType);

    return new BackReference<>(backReferenceableTableNamesView, backReferencedFieldName);
  }

  /**
   * @param backReferencedFieldName
   * @param backReferenceableTableNames
   * @param <T>                         the type of the {@link Entity}s the
   *                                    created {@link BackReference} can
   *                                    reference back
   * @return a new {@link BackReference} that can reference back the
   *         {@link Field}s with the given backReferencedFieldName of the
   *         {@link Entity}s of the {@link ITable}s with the given
   *         backReferenceableTableNames
   */
  public static <T extends Entity> BackReference<T> forBackReferencedFieldNameAndBackReferenceableTableNames(
    final String backReferencedFieldName,
    final ExtendedIterable<String> backReferenceableTableNames) {
    return new BackReference<>(backReferenceableTableNames, backReferencedFieldName);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getBackReferencedEntityId() {
    FIELD_VALIDATOR.assertIsNotEmpty(this);

    return optionalBackReferencedEntityCache.entityId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getBackReferencedTableId() {
    retrieveBackReferencedTableId();

    return optionalBackReferencedEntityCache.optionalTableId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getBackReferencedTableName() {
    FIELD_VALIDATOR.assertIsNotEmpty(this);

    final var backReferencedEntity = optionalBackReferencedEntityCache.optionalEntity();

    if (backReferencedEntity != null) {
      return backReferencedEntity.getParentTableName();
    }

    return getStoredBackReferencedTable().getName();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<BaseReference> getStoredBackReferencedBaseReferences() {
    if (isEmpty()) {
      return ImmutableList.createEmpty();
    }

    final var backReferencedField = //
    (BaseReference) //
    ENTITY_SEARCHER.getStoredFieldByName(getStoredBackReferencedEntity(), getBackReferencedFieldName());

    return ImmutableList.withElements(backReferencedField);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E getStoredBackReferencedEntity() {
    return getStoredBackReferencedTable().getStoredEntityById(getBackReferencedEntityId());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public ITable<E> getStoredBackReferencedTable() {
    // This part is not mandatory, but provides a better performance.
    final var backReferencedEntity = optionalBackReferencedEntityCache.optionalEntity();
    if (backReferencedEntity != null && backReferencedEntity.belongsToTable()) {
      return (ITable<E>) backReferencedEntity.getStoredParentTable();
    }

    if (belongsToDatabase()) {
      return (ITable<E>) DATABASE_SEARCHER.getStoredTableById(getStoredParentDatabase(), getBackReferencedTableId());
    }

    final var database = optionalBackReferencedEntityCache.optionalEntity().getStoredParentDatabase();

    return (ITable<E>) DATABASE_SEARCHER.getStoredTableById(database, getBackReferencedTableId());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FieldType getType() {
    return FieldType.BACK_REFERENCE;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return optionalBackReferencedEntityCache == null;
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
  public boolean referencesBackEntity(final Entity entity) {
    return //
    containsAny()
    && entity != null
    && getBackReferencedEntityId().equals(entity.getId());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesBackEntity() {
    return containsAny();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesBackEntityWithId(final String id) {
    return //
    containsAny()
    && getBackReferencedEntityId().equals(id);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean referencesBackField(final Field field) {
    return //
    field != null // NOSONAR: There is no advantage to spreading the conditions.
    && field.belongsToEntity()
    && containsAny()
    && getBackReferencedTableName().equals(field.getStoredParentEntity().getParentTableName())
    && getBackReferencedFieldName().equals(field.getName())
    && getBackReferencedEntityId().equals(field.getStoredParentEntity().getId());
  }

  /**
   * Clears the current {@link BackReference}.
   */
  void clear() {
    optionalBackReferencedEntityCache = null;
    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * Sets the given entity as back referenced entity to the current
   * {@link BackReference} without updating the back referenced field.
   * 
   * @param entity
   */
  @SuppressWarnings("unchecked")
  void setBackReferencedEntityOnly(final Entity entity) {
    final var entityId = entity.getId();
    final var castedEntity = (E) entity;
    if (entity.belongsToTable()) {
      final var table = entity.getStoredParentTable();
      final var tableId = table.getId();
      optionalBackReferencedEntityCache = new EntityCache<>(entityId, tableId, castedEntity);
    } else {
      optionalBackReferencedEntityCache = new EntityCache<>(entityId, null, castedEntity);
    }
    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  void setNullableValue(final Object optionalValue, final String optionalAdditionalValue) {
    final var id = (String) optionalValue;

    if (id == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.ID);
    }

    final var tableId = optionalAdditionalValue;

    if (tableId == null) {
      throw ArgumentIsNullException.forArgumentName("table id");
    }

    optionalBackReferencedEntityCache = new EntityCache<>(id, tableId, null);
  }

  /**
   * Retrieves the id of the table of the back referenced entity of the current
   * {@link BackReference} and caches it.
   * 
   * @throws RuntimeException if the current {@link BackReference} is empty
   */
  private void retrieveBackReferencedTableId() {
    FIELD_VALIDATOR.assertIsNotEmpty(this);

    var backReferencedTableId = optionalBackReferencedEntityCache.optionalTableId();

    if (backReferencedTableId == null) {
      final var backReferencedEntityId = optionalBackReferencedEntityCache.entityId();
      final var backReferencedEntity = optionalBackReferencedEntityCache.optionalEntity();
      final var backReferencedTable = backReferencedEntity.getStoredParentTable();
      backReferencedTableId = backReferencedTable.getId();

      optionalBackReferencedEntityCache = //
      new EntityCache<>(backReferencedEntityId, backReferencedTableId, backReferencedEntity);
    }
  }
}
