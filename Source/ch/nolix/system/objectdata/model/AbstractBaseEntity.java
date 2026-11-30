/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.foundation.util.IdCreator;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ClosedArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.DeletedArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.objectdata.modelflyweight.EntityFlyWeight;
import ch.nolix.system.objectdata.modelflyweight.VoidEntityFlyWeight;
import ch.nolix.system.objectdata.modelvalidator.EntityValidator;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.middata.adapter.DataAdapterAndSchemaReader;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IDatabase;
import ch.nolix.systemapi.objectdata.model.ITable;
import ch.nolix.systemapi.objectdata.modelflyweight.IEntityFlyWeight;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractBaseEntity implements Entity {
  private static final VoidEntityFlyWeight VOID_ENTITY_FLY_WEIGHT = new VoidEntityFlyWeight();

  private static final EntityValidator ENTITY_VALIDATOR = new EntityValidator();

  private ITable<? extends Entity> memberParentTable;

  private String memberId = IdCreator.createIdOf10HexadecimalCharacters();

  private DatabaseObjectState state = DatabaseObjectState.NEW;

  private String memberSaveStamp;

  private IEntityFlyWeight entityFlyweight = VOID_ENTITY_FLY_WEIGHT;

  private ExtendedIterable<AbstractField> fields;

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean belongsToDatabase() {
    return //
    memberParentTable != null
    && memberParentTable.belongsToDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean belongsToTable() {
    return memberParentTable != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void delete() {
    ENTITY_VALIDATOR.assertCanBeDeleted(this);

    /*
     * An Entity must not be referenced on deletion. This will be validated on
     * saving. But the delete method of an Entity must update all base back
     * references that references back the Entity.
     */
    BaseBackReferenceUpdater.updateBaseBackReferencesThatReferencesBackEntityForDeleteEntity(this);

    state = DatabaseObjectState.DELETED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getId() {
    return memberId;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getSaveStamp() {
    ENTITY_VALIDATOR.assertHasSaveStamp(this);

    return memberSaveStamp;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getShortDescription() {
    return getClass().getSimpleName() + " (id: " + getId() + ")";
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final DatabaseObjectState getState() {
    return state;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final IDatabase getStoredParentDatabase() {
    return getStoredParentTable().getStoredParentDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ITable<? extends Entity> getStoredParentTable() {
    ENTITY_VALIDATOR.assertBelongsToTable(this);

    return memberParentTable;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<AbstractField> getStoredFields() {
    extractFieldsIfNotExtracted();

    return fields;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean hasSaveStamp() {
    return memberSaveStamp != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isClosed() {
    return getState() == DatabaseObjectState.CLOSED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isConnectedWithRealDatabase() {
    return belongsToTable()
    && getStoredParentTable().isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isDeleted() {
    return getState() == DatabaseObjectState.DELETED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isEdited() {
    return getState() == DatabaseObjectState.EDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isLoaded() {
    return getState() == DatabaseObjectState.UNEDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isNew() {
    return getState() == DatabaseObjectState.NEW;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isReferencedInPersistedData() {
    return //
    belongsToTable()
    && isReferencedInPersistedDataWhenBelongsToTable();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isReferencedInPersistedDataIgnoringGivenEntities(
    final ExtendedIterable<String> entitiesToIgnoreIds) {
    return //
    belongsToTable()
    && isReferencedInPersistedDataIgnoringGivenEntitiesWhenBelongsToTable(entitiesToIgnoreIds);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    return getShortDescription();
  }

  protected final void initialize() {
    extractFieldsIfNotExtracted();
  }

  protected final void setInsertAction(final Runnable insertAction) {
    entityFlyweight = EntityFlyWeight.withInsertAction(insertAction);
  }

  /**
   * Closes the current {@link AbstractBaseEntity}.
   */
  final void close() {
    state = DatabaseObjectState.CLOSED;
  }

  abstract ExtendedIterable<AbstractField> findFields();

  final DataAdapterAndSchemaReader getStoredMidDataAdapterAndSchemaReader() {
    return ((Table<?>) getStoredParentTable()).getStoredMidDataDataAdapterAndSchemaReader();
  }

  final void noteInsertIntoDatabase() {
    getStoredFields().forEach(AbstractField::noteInsertIntoDatabase);

    entityFlyweight.noteInsertIntoDatabase();
  }

  /**
   * Sets the current {@link AbstractBaseEntity} as edited.
   *
   * @throws RuntimeException if the current {@link AbstractBaseEntity} is deleted
   *                          or closed
   */
  final void setEdited() {
    final var localState = getState();

    switch (state) {
      case NEW:
        // Does nothing.
        break;
      case UNEDITED:
        state = DatabaseObjectState.EDITED;
        break;
      case EDITED:
        // Does nothing.
        break;
      case DELETED:
        throw DeletedArgumentException.forArgument(this);
      case CLOSED:
        throw ClosedArgumentException.forArgument(this);
      default:
        throw InvalidArgumentException.forArgument(localState);
    }
  }

  /**
   * Sets the current {@link AbstractBaseEntity} as loaded and sets the given id
   * and saveStamp to the current {@link AbstractBaseEntity}.
   *
   * @param id
   * @param saveStamp
   * @throws RuntimeException if the current {@link AbstractBaseEntity} is not new
   * @throws RuntimeException if the given id is null or blank
   * @throws RuntimeException if the given saveStamp is null or blank
   */
  final void setLoadedAndIdAndSaveStamp(final String id, final String saveStamp) {
    ENTITY_VALIDATOR.assertIsNew(this);

    Validator.assertThat(id).thatIsNamed(LowerCaseVariableNameCatalog.ID).isNotBlank();
    Validator.assertThat(saveStamp).thatIsNamed(LowerCaseVariableNameCatalog.SAVE_STAMP).isNotBlank();

    this.state = DatabaseObjectState.UNEDITED;
    memberId = id;
    memberSaveStamp = saveStamp;
  }

  /**
   * Sets the given parentTable to the current {@link AbstractBaseEntity}.
   *
   * @param parentTable
   * @throws RuntimeException if the current {@link AbstractBaseEntity} cannot set
   *                          the given parentTable
   */
  final void setParentTable(final ITable<? extends Entity> parentTable) {
    ENTITY_VALIDATOR.assertCanSetParentTable(this, parentTable);

    memberParentTable = parentTable;

    getStoredFields().forEach(AbstractField::setParentColumnFromParentTable);
  }

  private boolean extractedFields() {
    return fields != null;
  }

  private void extractFieldsIfNotExtracted() {
    if (!extractedFields()) {
      extractFieldsWhenNotExtracted();
    }
  }

  private void extractFieldsWhenNotExtracted() {
    fields = findFields();

    fields.forEach(f -> f.setParentEntity(this));
  }

  private boolean isReferencedInPersistedDataIgnoringGivenEntitiesWhenBelongsToTable(
    final ExtendedIterable<String> entitiesToIgnoreIds) {
    final var localId = getId();

    return //
    getStoredParentTable()
      .getStoredColumnsThatReferenceMe()
      .containsMatching(c -> c.containsValueInPersistedDataIgnoringEntities(localId, entitiesToIgnoreIds));
  }

  private boolean isReferencedInPersistedDataWhenBelongsToTable() {
    final var localId = getId();

    return //
    getStoredParentTable()
      .getStoredColumnsThatReferenceMe()
      .containsMatching(c -> c.containsValueInPersistedData(localId));
  }
}
