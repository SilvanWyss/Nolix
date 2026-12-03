/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.license;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * Of the {@link KeyRefiner} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class KeyRefiner {
  /**
   * Prevents that an instance of the {@link KeyRefiner} can be created.
   */
  private KeyRefiner() {
  }

  /**
   * @param key
   * @return a refined key from the given key
   * @throws RuntimeException if the given key is null
   */
  public static String getRefinedKeyFromKey(final String key) {
    Validator.assertThat(key).thatIsNamed(LowerCaseVariableNameCatalog.KEY).isNotNull();

    return //
    key
      .replace(StringCatalog.MINUS, StringCatalog.EMPTY_STRING)
      .replace(StringCatalog.SPACE, StringCatalog.EMPTY_STRING);
  }
}
