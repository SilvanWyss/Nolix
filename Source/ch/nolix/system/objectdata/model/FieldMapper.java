/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.systemapi.objectdata.model.IColumn;
import ch.nolix.systemapi.objectdata.model.ITable;

/**
 * @author Silvan Wyss
 */
public final class FieldMapper {
  /**
   * Prevents that an instance of the {@link FieldMapper} can be created.
   */
  private FieldMapper() {
  }

  /**
   * @param column
   * @return a new {@link AbstractField} for the given column
   */
  public static AbstractField mapColumnToField(final IColumn column) {
    final var field = mapColumnToUnlinkedField(column);

    field.setParentColumn(column);

    return field;
  }

  /**
   * @param column
   * @return a new unlinked field for the given column
   */
  private static AbstractField mapColumnToUnlinkedField(final IColumn column) {
    final var fieldType = column.getFieldType();

    return //
    switch (fieldType) {
      case VALUE_FIELD ->
        ValueField.withValueType(column.getDataTypeClass());
      case OPTIONAL_VALUE_FIELD ->
        OptionalValueField.withValueType(column.getDataTypeClass());
      case MULTI_VALUE_FIELD ->
        MultiValueField.withValueType(column.getDataTypeClass());
      case REFERENCE ->
        createReferenceFromAbstractReferenceModelView(column);
      case OPTIONAL_REFERENCE ->
        createOptionalReferenceFromAbstractReferenceModelView(column);
      case MULTI_REFERENCE ->
        createMultiReferenceFromAbstractReferenceModelView(column);
      case BACK_REFERENCE ->
        createBackReferenceFromAbstractBackReferenceModelView(column);
      case OPTIONAL_BACK_REFERENCE ->
        createOptionalBackReferenceFromAbstractBackReferenceModelView(column);
      case MULTI_BACK_REFERENCE ->
        createMultiBackReferenceFromAbstractBackReferenceModelView(column);
    };
  }

  /**
   * @param column
   * @return a new {@link Reference} for the given column
   */
  private static Reference<AbstractBaseEntity> createReferenceFromAbstractReferenceModelView(
    final IColumn column) {
    final var referenceableTableNames = column.getStoredReferenceableTables().to(ITable::getName);

    return Reference.forReferenceableTableNames(referenceableTableNames);
  }

  /**
   * @param column
   * @return a new {@link OptionalReference} for the given column
   */
  private static OptionalReference<AbstractBaseEntity> createOptionalReferenceFromAbstractReferenceModelView(
    final IColumn column) {
    final var referenceableTableNames = column.getStoredReferenceableTables().to(ITable::getName);

    return OptionalReference.forReferenceableTableNames(referenceableTableNames);
  }

  /**
   * @param column
   * @return a new {@link MultiReference} for the given column
   */
  private static MultiReference<AbstractBaseEntity> createMultiReferenceFromAbstractReferenceModelView(
    final IColumn column) {
    final var referenceableTableNames = column.getStoredReferenceableTables().to(ITable::getName);

    return MultiReference.forReferenceableTableNames(referenceableTableNames);
  }

  /**
   * @param column
   * @return a new {@link BackReference} for the given column
   */
  private static BackReference<AbstractBaseEntity> createBackReferenceFromAbstractBackReferenceModelView(
    final IColumn column) {

    final var backReferenceableColumns = column.getStoredBackReferenceableColumns();
    final var backReferencedFieldName = backReferenceableColumns.getStoredFirstNonNull().getName();
    final var backReferenceableTablesView = backReferenceableColumns.getViewOf(IColumn::getStoredParentTable);
    final var backReferenceableTableNames = backReferenceableTablesView.getViewOf(ITable::getName);

    return //
    BackReference.forBackReferencedFieldNameAndBackReferenceableTableNames(
      backReferencedFieldName,
      backReferenceableTableNames);
  }

  /**
   * @param column
   * @return a new {@link OptionalBackReference} for the given column
   */
  private static OptionalBackReference<AbstractBaseEntity> //
  createOptionalBackReferenceFromAbstractBackReferenceModelView(
    final IColumn column) {

    final var backReferenceableColumns = column.getStoredBackReferenceableColumns();
    final var backReferencedFieldName = backReferenceableColumns.getStoredFirstNonNull().getName();
    final var backReferenceableTablesView = backReferenceableColumns.getViewOf(IColumn::getStoredParentTable);
    final var backReferenceableTableNamesView = backReferenceableTablesView.getViewOf(ITable::getName);

    return //
    OptionalBackReference.forBackReferencedFieldNameAndBackReferenceableTableNames(
      backReferencedFieldName,
      backReferenceableTableNamesView);
  }

  /**
   * @param column
   * @return a new {@link MultiBackReference} for the given column
   */
  private static MultiBackReference<AbstractBaseEntity> createMultiBackReferenceFromAbstractBackReferenceModelView(
    final IColumn column) {

    final var backReferenceableColumns = column.getStoredBackReferenceableColumns();
    final var backReferencedFieldName = backReferenceableColumns.getStoredFirstNonNull().getName();
    final var backReferenceableTablesView = backReferenceableColumns.getViewOf(IColumn::getStoredParentTable);
    final var backReferenceableTableNamesView = backReferenceableTablesView.getViewOf(ITable::getName);

    return //
    MultiBackReference.forBackReferencedFieldNameAndBackReferenceableTableNames(
      backReferencedFieldName,
      backReferenceableTableNamesView);
  }
}
