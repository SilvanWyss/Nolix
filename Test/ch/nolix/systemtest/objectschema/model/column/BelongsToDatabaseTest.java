/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectschema.model.column;

import static ch.nolix.base.validation.validator.Validator.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.system.objectschema.model.Column;
import ch.nolix.system.objectschema.model.Database;
import ch.nolix.system.objectschema.model.Table;
import ch.nolix.systemapi.database.databaseproperty.DataType;
import ch.nolix.systemapi.midschema.adapter.SchemaAdapter;
import ch.nolix.systemapi.midschema.fieldproperty.FieldType;

/**
 * @author Silvan Wyss
 */
final class BelongsToDatabaseTest {
  @Test
  void testCase_belongsToDatabase_whenBelongsToTableThatBelongsToDatabase() {
    // setup midSchemaAdapterMock
    final var midSchemaAdapterMock = mock(SchemaAdapter.class);
    when(midSchemaAdapterMock.loadTables()).thenReturn(ImmutableList.createEmpty());

    // setup database 
    final var database = Database.withNameAndMidSchemaAdapter("database", midSchemaAdapterMock);

    // setup table
    final var table = Table.withName("table");
    database.addTable(table);

    // setup testUnit
    final var testUnit = //
    Column.withIdAndNameAndContentModel(
      "id",
      "name",
      FieldType.VALUE_FIELD,
      DataType.INTEGER_4BYTE,
      ImmutableList.createEmpty(),
      ImmutableList.createEmpty());
    table.addColumn(testUnit);

    // verify setup
    assertThat(table.belongsToDatabase()).isTrue();
    assertThat(testUnit.belongsToTable()).isTrue();

    // execute
    final var result = testUnit.belongsToDatabase();

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_belongsToDatabase_whenBelongsToTableThatDoesNotBelongToDatabase() {
    // setup
    final var table = Table.withName("table");
    final var testUnit = //
    Column.withIdAndNameAndContentModel(
      "id",
      "name",
      FieldType.VALUE_FIELD,
      DataType.INTEGER_4BYTE,
      ImmutableList.createEmpty(),
      ImmutableList.createEmpty());
    table.addColumn(testUnit);

    // verify setup
    assertThat(table.belongsToDatabase()).isFalse();
    assertThat(testUnit.belongsToTable()).isTrue();

    // execute
    final var result = testUnit.belongsToDatabase();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_belongsToDatabase_whenDoesNotBelongToTable() {
    // setup
    final var testUnit = //
    Column.withIdAndNameAndContentModel(
      "id",
      "name",
      FieldType.VALUE_FIELD,
      DataType.INTEGER_4BYTE,
      ImmutableList.createEmpty(),
      ImmutableList.createEmpty());

    // verify setup
    assertThat(testUnit.belongsToTable()).isFalse();

    // execute
    final var result = testUnit.belongsToDatabase();

    // verify
    assertThat(result).isFalse();
  }
}
