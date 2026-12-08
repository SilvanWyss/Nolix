/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.sqlmiddata.sqlmapper;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.sql.sqltool.SqlLiteralMapper;

/**
 * @author Silvan Wyss
 */
final class SqlLiteralMapperTest {
  @ParameterizedTest
  @CsvSource({
  "'', '\'''\''",
  "A, '\''A'\''",
  "a, '\''a'\''",
  "text, '\''text'\''"
  })
  void testCase_mapNullableValueStringToSqlLiteral_whenGivenNullableValueIsNotNull(final String optionalValue,
    final String expectedResult) {
    // setup
    final var testUnit = new SqlLiteralMapper();

    // execute
    final var result = testUnit.mapNullableValueStringToSqlLiteral(optionalValue);

    // verify
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_mapNullableValueStringToSqlLiteral_whenGivenNullableValueStringIsNull() {
    // setup
    final var testUnit = new SqlLiteralMapper();

    // execute
    final var result = testUnit.mapNullableValueStringToSqlLiteral(null);

    // verify
    assertThat(result).isEqualTo("NULL");
  }
}
