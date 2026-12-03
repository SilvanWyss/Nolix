/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import java.util.Iterator;
import java.util.function.Predicate;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.system.database.databaseobjectexaminer.DatabaseObjectExaminer;
import ch.nolix.system.objectdata.fieldvalidator.MultiValueFieldValidator;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.objectdata.model.IMultiValueField;
import ch.nolix.systemapi.objectdata.model.IMultiValueFieldEntry;

/**
 * @author Silvan Wyss
 * @param <V> the type of the values of a {@link MultiValueField}.
 */
public final class MultiValueField<V> extends AbstractBaseValueField<V> implements IMultiValueField<V> {
  private static final DatabaseObjectExaminer DATABASE_OBJECT_TOOL = new DatabaseObjectExaminer();

  private static final MultiValueFieldValidator MULTI_VALUE_VALIDATOR = new MultiValueFieldValidator();

  private boolean loadedAllPersistedValues;

  private final LinkedList<MultiValueFieldEntry<V>> localEntries = LinkedList.createEmpty();

  /**
   * Creates a new {@link MultiValueField} with the given valueType.
   * 
   * @param valueType
   */
  private MultiValueField(final Class<V> valueType) {
    super(valueType);
  }

  /**
   * @param valueType
   * @param <V2>      the type of the values of the created
   *                  {@link MultiValueField}
   * @return a new empty {@link MultiValueField} for values of the given valueType
   * @throws RuntimeException if the given valueType is null
   */
  public static <V2> MultiValueField<V2> withValueType(final Class<V2> valueType) {
    return new MultiValueField<>(valueType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addValue(final V value) {
    assertCanAddValue(value);

    updateStateForAddValue(value);

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clear() {
    getAllStoredValues().forEach(this::removeValue);

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<V> getAllStoredValues() {
    if (isConnectedWithRealDatabase()) {
      updateStateForLoadAllPersistedValuesIfNotLoaded();
    }

    return getStoredValuesFromAllNewOrLoadedOrEditedLocalEntries();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<? extends IMultiValueFieldEntry<V>> getStoredNewAndDeletedEntries() {
    return localEntries.getStoredSelected(DATABASE_OBJECT_TOOL::isNewOrDeleted);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FieldType getType() {
    return FieldType.MULTI_VALUE_FIELD;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return //
    localEntries.isEmpty()
    && isEmptyWhenDoesNotHaveLocalEntries();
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
  public Iterator<V> iterator() {
    return getAllStoredValues().iterator();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean loadedAllPersistedValues() {
    return loadedAllPersistedValues;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeFirstValue(final Predicate<V> selector) {
    final var value = getAllStoredValues().getOptionalStoredFirst(selector);

    value.ifPresent(this::removeValue);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeValue(final V value) {
    MULTI_VALUE_VALIDATOR.assertCanRemoveValue(this, value);

    updateStateForLoadAllPersistedValuesIfNotLoaded();

    updateStateForRemoveValue(value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  void setNullableValue(final Object optionalValue, final String optionalAdditionalValue) {
    // Does nothing.
  }

  /**
   * @param value
   * @throws RuntimeException if the current {@link MultiValueField} cannot add
   *                          the given value
   */
  private void assertCanAddValue(final V value) {
    MULTI_VALUE_VALIDATOR.assertCanAddValue(this, value);
  }

  /**
   * @return the values of the local entries of the current
   *         {@link MultiValueField} that are new, loaded or edited
   */
  private ExtendedIterable<V> getStoredValuesFromAllNewOrLoadedOrEditedLocalEntries() {
    final ILinkedList<V> values = LinkedList.createEmpty();

    for (final var e : localEntries) {
      if (DATABASE_OBJECT_TOOL.isNewOrLoadedOrEdited(e)) {
        values.addAtEnd(e.getStoredValue());
      }
    }

    return values;
  }

  /**
   * @return true if the current {@link MultiValueField} is empty for the case
   *         that it does not have local entries, false otherwise
   */
  private boolean isEmptyWhenDoesNotHaveLocalEntries() {
    return getAllStoredValues().isEmpty();
  }

  /**
   * @return all persisted entries of the current {@link MultiValueField}
   */
  @SuppressWarnings("unchecked")
  private ExtendedIterable<MultiValueFieldEntry<V>> loadAllPersistedValues() {
    return //
    getStoredDataAndSchemaAdapter().loadMultiValueValues(
      getStoredParentEntity().getStoredParentTable().getName(),
      getStoredParentEntity().getId(),
      getName())
      .to(mve -> MultiValueFieldEntry.loadedEntryForMultiValueAndValue(this, (V) mve));
  }

  /**
   * Adds a new entry for the given value to the local entries of the current
   * {@link MultiValueField}.
   * 
   * @param value
   */
  private void updateStateForAddValue(final V value) {
    final var newEntry = MultiValueFieldEntry.newEntryForMultiValueAndValue(this, value);

    localEntries.addAtEnd(newEntry);
  }

  /**
   * Loads all persisted entries of the current {@link MultiValueField} and adds
   * them to its local entries.
   */
  private void updateStateForLoadAllPersistedValues() {
    loadedAllPersistedValues = true;

    localEntries.addAtEnd(loadAllPersistedValues());
  }

  /**
   * Loads all persisted entries of the current {@link MultiValueField} if they
   * are not loaded yet.
   */
  private void updateStateForLoadAllPersistedValuesIfNotLoaded() {
    if (!loadedAllPersistedValues()) {
      updateStateForLoadAllPersistedValues();
    }
  }

  /**
   * Sets the entry of the given value of the current {@link MultiValueField} as
   * deleted.
   * 
   * @param value
   */
  private void updateStateForRemoveValue(final V value) {
    final var entry = localEntries.getStoredFirst(e -> e.getStoredValue() == value);

    entry.setDeleted();
  }
}
