/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.objectdata.fieldvalidator.StandardFieldValidator;
import ch.nolix.system.objectdata.modelflyweight.FieldFlyWeight;
import ch.nolix.system.objectdata.modelflyweight.VoidFieldFlyWeight;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.middata.adapter.DataAdapterAndSchemaReader;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.Field;
import ch.nolix.systemapi.objectdata.model.IColumn;
import ch.nolix.systemapi.objectdata.model.IDatabase;
import ch.nolix.systemapi.objectdata.model.ITable;
import ch.nolix.systemapi.objectdata.modelflyweight.IFieldFlyWeight;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractField implements Field {
  private static final StandardFieldValidator FIELD_VALIDATOR = new StandardFieldValidator();

  private static final VoidFieldFlyWeight VOID_FIELD_FLY_WEIGHT = new VoidFieldFlyWeight();

  private Entity memberParentEntity;

  private IColumn memberParentColumn;

  private IFieldFlyWeight fieldFlyWeight = VOID_FIELD_FLY_WEIGHT;

  private boolean edited;

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean belongsToDatabase() {
    return //
    memberParentEntity != null
    && memberParentEntity.belongsToDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean belongsToEntity() {
    return memberParentEntity != null;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean belongsToTable() {
    return //
    memberParentEntity != null
    && memberParentEntity.belongsToTable();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getName() {
    if (knowsParentColumn()) {
      return getStoredParentColumn().getName();
    }

    if (belongsToEntity()) {
      return ReflectionTool.getNameOfFirstFieldThatHasValue(getStoredParentEntity(), this);
    }

    throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "cannot evaluate name");
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final DatabaseObjectState getState() {
    if (!belongsToEntity()) {
      return DatabaseObjectState.NEW;
    }

    return getStateWhenBelongsToEntity();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final IColumn getStoredParentColumn() {
    FIELD_VALIDATOR.assertKnowsParentColumn(this);

    return memberParentColumn;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final IDatabase getStoredParentDatabase() {
    return getStoredParentEntity().getStoredParentDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final AbstractBaseEntity getStoredParentEntity() {
    FIELD_VALIDATOR.assertBelongsToEntity(this);

    return (AbstractBaseEntity) memberParentEntity;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ITable<? extends Entity> getStoredParentTable() {
    return getStoredParentEntity().getStoredParentTable();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isClosed() {
    return //
    belongsToEntity()
    && getStoredParentEntity().isClosed();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isConnectedWithRealDatabase() {
    return //
    belongsToEntity()
    && getStoredParentEntity().isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isDeleted() {
    return //
    belongsToEntity()
    && getStoredParentEntity().isDeleted();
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
    return //
    !belongsToEntity()
    || getStoredParentEntity().isDeleted();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean knowsParentColumn() {
    return memberParentColumn != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void setUpdateAction(final Runnable updateAction) {
    fieldFlyWeight = FieldFlyWeight.withUpdateAction(updateAction);
  }

  /**
   * @return the {@link DataAdapterAndSchemaReader} of the parent entity of the
   *         current {@link AbstractField}
   */
  protected final DataAdapterAndSchemaReader getStoredDataAndSchemaAdapter() {
    return getStoredParentEntity().getStoredMidDataAdapterAndSchemaReader();
  }

  /**
   * Sets the current {@link AbstractField} as edited and runs its update action
   * if it has one.
   */
  protected final void setAsEditedAndRunPossibleUpdateAction() {
    if (belongsToEntity()) {
      getStoredParentEntity().setEdited();
    }

    edited = true;

    fieldFlyWeight.noteUpdate();
  }

  /**
   * Notes that the current {@link AbstractField} is inserted into a database.
   */
  protected abstract void noteInsertIntoDatabase();

  /**
   * Sets the given optionalValue and optionalAdditionalValue to the current
   * {@link AbstractField}.
   *
   * @param optionalValue
   * @param optionalAdditionalValue
   */
  abstract void setNullableValue(Object optionalValue, String optionalAdditionalValue);

  /**
   * Sets the given parentColumn to the current {@link AbstractField}.
   *
   * @param parentColumn
   * @throws RuntimeException if the given parentColumn is null
   */
  final void setParentColumn(final IColumn parentColumn) {
    Validator.assertThat(parentColumn).thatIsNamed("parent column").isNotNull();

    memberParentColumn = parentColumn;
  }

  /**
   * Sets the column of the parent table of the parent entity of the current
   * {@link AbstractField} that has the name of the current
   * {@link AbstractField} as its parent column.
   */
  final void setParentColumnFromParentTable() {
    final var name = getName();

    final var localParentColumn = //
    getStoredParentEntity().getStoredParentTable().getStoredColumns().getStoredFirst(c -> c.hasName(name));

    setParentColumn(localParentColumn);
  }

  /**
   * Sets the given parentEntity to the current {@link AbstractField}.
   *
   * @param parentEntity
   * @throws RuntimeException if the given parentEntity is null
   * @throws RuntimeException if the current {@link AbstractField} belongs already
   *                          to a {@link Entity}
   */
  final void setParentEntity(final Entity parentEntity) {
    Validator.assertThat(parentEntity).thatIsNamed("parent entity").isNotNull();
    FIELD_VALIDATOR.assertDoesNotBelongToEntity(this);

    memberParentEntity = parentEntity;
    setParentColumnFromParentTableIfParentEntityBelongsToTable(parentEntity);
  }

  /**
   * @return the state of the current {@link AbstractField} for the case that it
   *         belongs to an entity
   */
  private DatabaseObjectState getStateWhenBelongsToEntity() {
    final var parentEntityState = getStoredParentEntity().getState();

    return //
    switch (parentEntityState) {
      case NEW ->
        DatabaseObjectState.NEW;
      case UNEDITED ->
        DatabaseObjectState.UNEDITED;
      case EDITED ->
        getStateWhenParentFieldIsEdited();
      case DELETED ->
        DatabaseObjectState.DELETED;
      case CLOSED ->
        DatabaseObjectState.CLOSED;
      default ->
        throw //
        InvalidArgumentException.forArgumentAndArgumentName(parentEntityState, LowerCaseVariableNameCatalog.STATE);
    };
  }

  /**
   * @return the state of the current {@link AbstractField} for the case that
   *         its parent entity is edited
   */
  private DatabaseObjectState getStateWhenParentFieldIsEdited() {
    if (!edited) {
      return DatabaseObjectState.UNEDITED;
    }

    return DatabaseObjectState.EDITED;
  }

  /**
   * Sets the parent column of the current {@link AbstractField} from the parent
   * table of the given parentEntity if the given parentEntity belongs to a
   * table.
   * 
   * @param parentEntity
   */
  private void setParentColumnFromParentTableIfParentEntityBelongsToTable(final Entity parentEntity) {
    if (parentEntity.belongsToTable()) {
      setParentColumnFromParentTable();
    }
  }
}
