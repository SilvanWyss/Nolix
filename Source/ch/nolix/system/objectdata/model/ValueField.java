/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.system.objectdata.fieldvalidator.ValueFieldValidator;
import ch.nolix.system.objectdata.valuemapper.ValueMapper;
import ch.nolix.systemapi.database.databaseproperty.DataType;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.objectdata.model.IValueField;

/**
 * @author Silvan Wyss
 * @param <V> the type of the values of a {@link ValueField}.
 */
public final class ValueField<V> extends AbstractBaseValueField<V> implements IValueField<V> {
  private static final ValueFieldValidator VALUE_VALIDATOR = new ValueFieldValidator();

  private static final ValueMapper VALUE_MAPPER = new ValueMapper();

  private V internalValue;

  /**
   * Creates a new {@link ValueField} with the given valueType.
   * 
   * @param valueType
   */
  private ValueField(final Class<V> valueType) {
    super(valueType);
  }

  /**
   * @param initialValue
   * @param <V2>         the type of the given initialValue
   * @return a new {@link ValueField} with the given initialValue
   * @throws RuntimeException if the given initialValue is null
   */
  public static <V2> ValueField<V2> withInitialValue(final V2 initialValue) {
    @SuppressWarnings("unchecked")
    final var value = (ValueField<V2>) ValueField.withValueType(initialValue.getClass());

    value.setValue(initialValue);

    return value;
  }

  /**
   * @param valueType
   * @param <V2>      the type of the values of the created {@link ValueField}
   * @return a new empty {@link ValueField} for values of the given valueType
   * @throws RuntimeException if the given valueType is null
   */
  public static <V2> ValueField<V2> withValueType(final Class<V2> valueType) {
    return new ValueField<>(valueType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public V getStoredValue() {
    VALUE_VALIDATOR.assertIsNotEmpty(this);

    return internalValue;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FieldType getType() {
    return FieldType.VALUE_FIELD;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return internalValue == null;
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
  public void setValue(final V value) {
    VALUE_VALIDATOR.assertCanSetValue(this, value);

    updateStateForSetValue(value);

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setValueFromString(final String string) {
    final var dataType = DataType.forClass(getValueType());

    @SuppressWarnings("unchecked")
    final var value = (V) VALUE_MAPPER.mapStringToValue(string, dataType);

    setValue(value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  void setNullableValue(final Object optionalValue, final String optionalAdditionalValue) {
    internalValue = (V) optionalValue;
  }

  /**
   * Sets the given value to the current {@link ValueField}.
   * 
   * @param value
   */
  private void updateStateForSetValue(final V value) {
    internalValue = value;
  }
}
