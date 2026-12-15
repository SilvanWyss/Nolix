/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.valuemapper;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.database.blob.Blob;
import ch.nolix.system.objectdata.valuemapper.ValueMapper;
import ch.nolix.systemapi.database.databaseproperty.DataType;

/**
 * @author Silvan Wyss
 */
final class ValueMapperTest {
  @Test
  void testCase_mapStringToValue_whenGivenDataTypeIsNull() {
    // setup
    final var testUnit = new ValueMapper();

    // execute & verify
    assertThatRunning(() -> testUnit.mapStringToValue("25", null)).throwsException();
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsABlob() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("data", DataType.BLOB);

    // verify
    final var expectedResult = Blob.fromString("data");
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsABoolean() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("true", DataType.BOOLEAN);

    // verify
    final Boolean expectedResult = Boolean.TRUE;
    assertThat(result).is(expectedResult);
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsAByte() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("25", DataType.INTEGER_1BYTE);

    // verify
    final byte expectedResult = 25;
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsADouble() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("3.141592653589", DataType.FLOATING_POINT_NUMBER_8BYTE);

    // verify
    final double expectedResult = 3.141592653589;
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsAFloat() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("3.141592", DataType.FLOATING_POINT_NUMBER_4BYTE);

    // verify
    final float expectedResult = 3.141592F;
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsALong() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("25000000000", DataType.INTEGER_8BYTE);

    // verify
    final long expectedResult = 25_000_000_000L;
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsAnInt() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("25000000", DataType.INTEGER_4BYTE);

    // verify
    final int expectedResult = 25_000_000;
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsAShort() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("25000", DataType.INTEGER_2BYTE);

    // verify
    final short expectedResult = 25_000;
    assertThat(result).isEqualTo(expectedResult);
  }

  @Test
  void testCase_mapStringToValue_whenGivenStringRepresentsAString() {
    // setup
    final var testUnit = new ValueMapper();

    // execute
    final var result = testUnit.mapStringToValue("Lorem ipsum", DataType.STRING);

    // verify
    final String expectedResult = "Lorem ipsum";
    assertThat(result).isEqualTo(expectedResult);
  }
}
