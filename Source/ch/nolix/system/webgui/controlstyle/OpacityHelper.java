/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.controlstyle;

import ch.nolix.base.validation.validator.Validator;

/**
 * @author Silvan Wyss
 */
public final class OpacityHelper {
  /**
   * Prevents that an instance of the {@link OpacityHelper} can be created.
   */
  private OpacityHelper() {
  }

  /**
   * @param string
   * @return the opacity the given string represents
   * @throws RuntimeException if the given string does not represent an opacity
   */
  public static double getOpacityFromString(final String string) {
    Validator.assertThat(string).isNotBlank();

    if (!string.endsWith("%")) {
      return Double.valueOf(string);
    }

    return Double.valueOf(string.substring(0, string.length() - 1)) / 100;
  }
}
