/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.verticalstack;

import ch.nolix.base.web.cssmodel.CssProperty;
import ch.nolix.baseapi.web.csscatalog.CssPropertyNameCatalog;
import ch.nolix.systemapi.control.verticalstack.IVerticalStack;
import ch.nolix.systemapi.gui.guiproperty.HorizontalContentAlignment;

/**
 * @author Silvan Wyss
 */
public final class VerticalStackCssBuilderHelper {
  /**
   * Prevents that an instance of the {@link VerticalStackCssBuilderHelper} can be
   * created.
   */
  private VerticalStackCssBuilderHelper() {
  }

  /**
   * @param verticalStack
   * @return a new {@link CssProperty} for the content alignment of the given
   *         verticalStack
   */
  public static CssProperty createCssPropertyForContentAlignmentOfVerticalStack(final IVerticalStack verticalStack) {
    final var contentAlignment = verticalStack.getContentAlignment();

    return createCssPropertyForContentAlignment(contentAlignment);
  }

  /**
   * @param contentAlignment
   * @return a new CSS property for the given contentAlignment
   */
  private static CssProperty createCssPropertyForContentAlignment(final HorizontalContentAlignment contentAlignment) {
    return //
    switch (contentAlignment) {
      case LEFT ->
        CssProperty.withNameAndValue(CssPropertyNameCatalog.ALIGN_ITEMS, "start");
      case CENTER ->
        CssProperty.withNameAndValue(CssPropertyNameCatalog.ALIGN_ITEMS, "center");
      case RIGHT ->
        CssProperty.withNameAndValue(CssPropertyNameCatalog.ALIGN_ITEMS, "end");
    };
  }
}
