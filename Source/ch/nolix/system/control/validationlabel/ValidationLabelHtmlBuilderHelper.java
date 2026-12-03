/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.validationlabel;

import ch.nolix.systemapi.control.validationlabel.IValidationLabel;

/**
 * @author Silvan Wyss
 */
public final class ValidationLabelHtmlBuilderHelper {
  /**
   * Prevents that an instance of the {@link ValidationLabelHtmlBuilderHelper}
   * can be created.
   */
  private ValidationLabelHtmlBuilderHelper() {
  }

  /**
   * @param validationLabel
   * @return the inner text of the HTML div for the given validationLabel
   */
  public static String getHtmlDivInnerTextForValidationLabel(final IValidationLabel validationLabel) {
    if (validationLabel.containsAny()) {
      return validationLabel.getError().getMessage() + "\u2800";
    }

    return "\u2800";
  }
}
