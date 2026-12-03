/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.verticalstack;

import ch.nolix.base.web.htmlmodel.HtmlElement;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.systemapi.control.verticalstack.IVerticalStack;
import ch.nolix.systemapi.webgui.main.Control;

/**
 * @author Silvan Wyss
 */
public final class VerticalStackHtmlBuilderHelper {
  /**
   * Prevents that an instance of the {@link VerticalStackHtmlBuilderHelper} can
   * be created.
   */
  private VerticalStackHtmlBuilderHelper() {
  }

  /**
   * @param verticalStack
   * @return new {@link HtmlElement}s for the child controls of the given
   *         verticalStack
   */
  public static ExtendedIterable<HtmlElement> createHtmlElementsForChildControlsOfVerticalStack(
    final IVerticalStack verticalStack) {
    return verticalStack.getStoredChildControls().to(VerticalStackHtmlBuilderHelper::createHtmlElementsForChildControl);
  }

  /**
   * @param childControl
   * @return a new HTML element that contains the HTML of the given childControl
   */
  private static HtmlElement createHtmlElementsForChildControl(final Control<?, ?> childControl) {
    return HtmlElement.withTypeAndChildElement(HtmlElementTypeCatalog.DIV, childControl.getHtml());
  }
}
