/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.generalcatalog.variablenamecatalog;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.stringtool.StringTool;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PluralPascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
final class PluralPascalCaseVariableCatalogTest {
  @Test
  void testCase_constants() {
    // setup
    final var exceptions = //
    LinkedList.withElement(PluralPascalCaseVariableNameCatalog.GUIS, PluralPascalCaseVariableNameCatalog.URLS);

    // verify
    for (final var c : ReflectionTool
      .getStoredPublicStaticFieldValuesOfClass(PluralPascalCaseVariableNameCatalog.class)) {
      assertThat(c).isOfType(String.class);

      final var stringValue = c.toString();
      if (!exceptions.containsEqual(stringValue)) {
        assertThat(stringValue).fulfills(StringTool::isPascalCase);
      }
    }
  }
}
