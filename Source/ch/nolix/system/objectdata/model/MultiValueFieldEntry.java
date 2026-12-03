/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.database.databaseobjectvalidator.AbstractDatabaseObjectValidator;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;
import ch.nolix.systemapi.objectdata.model.IMultiValueField;
import ch.nolix.systemapi.objectdata.model.IMultiValueFieldEntry;

/**
 * @author Silvan Wyss
 * @param <V> the type of the value of a {@link MultiValueFieldEntry}.
 */
public final class MultiValueFieldEntry<V>
extends AbstractDatabaseObjectValidator<MultiValueFieldEntry<V>>
implements IMultiValueFieldEntry<V> {
  private final IMultiValueField<V> parentMultiValue;

  private DatabaseObjectState state;

  private final V value;

  /**
   * Creates a new {@link MultiValueFieldEntry} with the given parentMultiValue,
   * initialState and value.
   * 
   * @param parentMultiValue
   * @param initialState
   * @param value
   */
  private MultiValueFieldEntry(
    final IMultiValueField<V> parentMultiValue,
    final DatabaseObjectState initialState,
    final V value) {
    Validator.assertThat(parentMultiValue).thatIsNamed("parent MultiValue").isNotNull();
    Validator.assertThat(initialState).thatIsNamed("initial state").isNotNull();
    Validator.assertThat(value).thatIsNamed(LowerCaseVariableNameCatalog.VALUE).isNotNull();

    this.parentMultiValue = parentMultiValue;
    state = initialState;
    this.value = value;
  }

  /**
   * @param multiValue
   * @param value
   * @param <V2>       the type of the given value
   * @return a new loaded {@link MultiValueFieldEntry} for the given multiValue
   *         and value
   */
  public static <V2> MultiValueFieldEntry<V2> loadedEntryForMultiValueAndValue(
    final IMultiValueField<V2> multiValue,
    final V2 value) {
    return new MultiValueFieldEntry<>(multiValue, DatabaseObjectState.UNEDITED, value);
  }

  /**
   * @param multiValue
   * @param value
   * @param <V2>       the type of the given value
   * @return a new new {@link MultiValueFieldEntry} for the given multiValue and
   *         value
   */
  public static <V2> MultiValueFieldEntry<V2> newEntryForMultiValueAndValue(
    final IMultiValueField<V2> multiValue,
    final V2 value) {
    return new MultiValueFieldEntry<>(multiValue, DatabaseObjectState.NEW, value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DatabaseObjectState getState() {
    return //
    switch (getStoredParentMultiValue().getState()) {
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
  public IMultiValueField<V> getStoredParentMultiValue() {
    return parentMultiValue;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public V getStoredValue() {
    return value;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isClosed() {
    return getStoredParentMultiValue().isClosed();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return getStoredParentMultiValue().isConnectedWithRealDatabase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isDeleted() {
    return getStoredParentMultiValue().isDeleted();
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
   * Sets the current {@link MultiValueFieldEntry} as deleted.
   * 
   * @throws RuntimeException if the current {@link MultiValueFieldEntry} is not
   *                          loaded
   */
  void setDeleted() {
    assertIsLoaded(this);

    state = DatabaseObjectState.DELETED;
  }
}
