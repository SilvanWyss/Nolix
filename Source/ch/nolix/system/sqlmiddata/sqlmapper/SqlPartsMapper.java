/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlmiddata.sqlmapper;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.sql.sqltool.SqlLiteralMapper;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.middata.model.ValueStringFieldDto;
import ch.nolix.systemapi.sqlmiddata.sqlmapper.ISqlPartsMapper;

/**
 * @author Silvan Wyss
 */
public final class SqlPartsMapper implements ISqlPartsMapper {
  private static final SqlLiteralMapper SQL_LITERAL_MAPPER = new SqlLiteralMapper();

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<String> mapValueStringFieldDtoToColumnNames(final ValueStringFieldDto valueStringFieldDto) {
    final var columnName = valueStringFieldDto.columnName();

    if (valueStringFieldDto.optionalAdditionalValue() != null) {
      final var additionalColumnName = columnName + "Table";

      return ImmutableList.withElements(columnName, additionalColumnName);
    }

    return ImmutableList.withElements(columnName);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<String> mapValueStringFieldDtoToSqlValueLiterals(
    final ValueStringFieldDto valueStringFieldDto) {
    final var optionalValueString = valueStringFieldDto.optionalValueString();
    final var valueSqlLiteral = SQL_LITERAL_MAPPER.mapNullableValueStringToSqlLiteral(optionalValueString);
    final var optionalAdditionalValue = valueStringFieldDto.optionalAdditionalValue();

    if (optionalAdditionalValue != null) {
      final var additionalValueSqlLiteral = //
      SQL_LITERAL_MAPPER.mapNullableValueStringToSqlLiteral(optionalAdditionalValue);

      return ImmutableList.withElements(valueSqlLiteral, additionalValueSqlLiteral);
    }

    return ImmutableList.withElements(valueSqlLiteral);
  }
}
