/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.environment.filesystem;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.baseapi.environment.filesystem.FileExtensionCatalog;

/**
 * @author Silvan Wyss
 */
final class FileExtensionCatalogTest {
  @Test
  void testCase_constants() {
    // verify
    for (final var c : ReflectionTool.getStoredPublicStaticFieldValuesOfClass(FileExtensionCatalog.class)) {
      assertThat(c).isOfType(String.class);
    }
  }
}
