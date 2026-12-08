/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapitest.midschema.databasestructure;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.systemapi.midschema.databasestructure.FixDatabasePropertyCatalogue;

/**
 * @author Silvan Wyss
 */
final class FixDatabasePropertyCatalogueTest {
  @Test
  void testCase_numberOfEntityFields() {
    // execute
    final var result = FixDatabasePropertyCatalogue.NUMBER_OF_ENTITY_META_FIELDS;

    // verify
    assertThat(result).isEqualTo(4);
  }
}
