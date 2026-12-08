/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.schemamapper;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.system.objectdata.schemamapper.ColumnMapper;

/**
 * @author Silvan Wyss
 */
final class ColumnMapperTest {
  @Test
  void testCase_mapFieldToColumn_whenGivenFieldIsNull() {
    // setup
    final var testUnit = new ColumnMapper();

    // execute & verify
    assertThatRunning(() -> testUnit.mapFieldToColumn(null, "column_id", ImmutableList.createEmpty()))
      .throwsException()
      .ofType(InvalidArgumentException.class);
  }
}
