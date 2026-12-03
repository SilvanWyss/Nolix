/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.objectdata.fieldvalidator.OptionalValueFieldValidator;
import ch.nolix.system.objectdata.valuemapper.ValueMapper;
import ch.nolix.systemapi.database.databaseproperty.DataType;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;
import ch.nolix.systemapi.objectdata.model.IOptionalValueField;

/**
 * @author Silvan Wyss
 * @param <V> the type of the value of a {@link OptionalValueField}.
 */
public final class OptionalValueField<V> extends AbstractBaseValueField<V> implements IOptionalValueField<V> {
  private static final OptionalValueFieldValidator OPTIONAL_VALUE_VALIDATOR = new OptionalValueFieldValidator();

  private static final ValueMapper VALUE_MAPPER = new ValueMapper();

  private V internalValue;

  /**
   * Creates a new {@link OptionalValueField} with the given valueType.
   * 
   * @param valueType
   */
  private OptionalValueField(final Class<V> valueType) {
    super(valueType);
  }

  /**
   * @param initialValue
   * @param <V2>         the type of the given initialValue
   * @return a new {@link OptionalValueField} with the given initialValue
   * @throws RuntimeException if the given initialValue is null
   */
  public static <V2> OptionalValueField<V2> withInitialValue(final V2 initialValue) {
    @SuppressWarnings("unchecked")
    final var optionalValue = (OptionalValueField<V2>) OptionalValueField.withValueType(initialValue.getClass());

    optionalValue.setValue(initialValue);

    return optionalValue;
  }

  /**
   * @param valueType
   * @param <V2>      the type of the values of the created
   *                  {@link OptionalValueField}
   * @return a new empty {@link OptionalValueField} for values of the given
   *         valueType
   * @throws RuntimeException if the given valueType is null
   */
  public static <V2> OptionalValueField<V2> withValueType(final Class<V2> valueType) {
    return new OptionalValueField<>(valueType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clear() {
    internalValue = null;

    setAsEditedAndRunPossibleUpdateAction();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public V getStoredValue() {
    OPTIONAL_VALUE_VALIDATOR.assertIsNotEmpty(this);

    return internalValue;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FieldType getType() {
    return FieldType.OPTIONAL_VALUE_FIELD;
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
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setValue(final V value) {
    OPTIONAL_VALUE_VALIDATOR.assertCanSetValue(this, value);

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
   * Sets the given value to the current {@link OptionalValueField}.
   * 
   * @param value
   * @throws RuntimeException if the given value is null
   */
  private void updateStateForSetValue(final V value) {
    Validator.assertThat(value).thatIsNamed(LowerCaseVariableNameCatalog.VALUE).isNotNull();

    internalValue = value;
  }
}
