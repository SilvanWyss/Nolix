/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.horizontalstack;

import ch.nolix.base.web.htmlmodel.HtmlElement;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.systemapi.control.horizontalstack.IHorizontalStack;
import ch.nolix.systemapi.webgui.main.Control;

/**
 * @author Silvan Wyss
 */
public final class HorizontalStackHtmlBuilderHelper {
  /**
   * Prevents that an instance of the {@link HorizontalStackHtmlBuilderHelper}
   * can be created.
   */
  private HorizontalStackHtmlBuilderHelper() {
  }

  /**
   * @param horizontalStack
   * @return new {@link HtmlElement}s for the child controls of the given
   *         horizontalStack
   */
  public static ExtendedIterable<HtmlElement> createHtmlElementsForChildControlsOfHorizontalStack(
    final IHorizontalStack horizontalStack) {
    return //
    horizontalStack.getStoredChildControls().to(HorizontalStackHtmlBuilderHelper::createHtmlElementsForChildControl);
  }

  /**
   * @param childControl
   * @return a new HTML element that contains the HTML of the given childControl
   */
  private static HtmlElement createHtmlElementsForChildControl(final Control<?, ?> childControl) {
    return HtmlElement.withTypeAndChildElement(HtmlElementTypeCatalog.DIV, childControl.getHtml());
  }
}
