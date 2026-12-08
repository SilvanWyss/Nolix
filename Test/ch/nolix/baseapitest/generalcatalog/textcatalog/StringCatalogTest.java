/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.generalcatalog.textcatalog;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;

/**
 * @author Silvan Wyss
 */
final class StringCatalogTest {
  @Test
  void testCase_constants() {
    // verify
    for (final var f : StringCatalog.class.getFields()) {
      assertThat(ReflectionTool.isPublic(f)).isTrue();
      assertThat(ReflectionTool.isStatic(f)).isTrue();
      assertThat(ReflectionTool.getValueOfStaticField(f).getClass()).is(String.class);
    }
  }
}
