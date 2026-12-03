/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.validationlabel;

import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class ValidationLabelHeaderCatalog {
  public static final String ERROR_HEADER = PascalCaseVariableNameCatalog.ERROR;

  /**
   * Prevents that an instance of the {@link ValidationLabelHeaderCatalog} can be
   * created.
   */
  private ValidationLabelHeaderCatalog() {
  }
}
