/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.floatcontainer;

import ch.nolix.base.web.htmlmodel.HtmlElement;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.systemapi.webgui.main.Control;

/**
 * @author Silvan Wyss
 */
public final class FloatContainerHtmlBuilderHelper {
  /**
   * Prevents that an instance of the {@link FloatContainerHtmlBuilderHelper} can
   * be created.
   */
  private FloatContainerHtmlBuilderHelper() {
  }

  /**
   * @param floatContainer
   * @return new {@link HtmlElement}s for the child controls of the given
   *         floatContainer
   */
  public static ExtendedIterable<HtmlElement> createHtmlElementsForChildControlsOfFloatContainer(
    final FloatContainer floatContainer) {
    return //
    floatContainer.getStoredChildControls().to(FloatContainerHtmlBuilderHelper::createHtmlElementsForChildControl);
  }

  /**
   * @param childControl
   * @return a new HTML element that contains the HTML of the given childControl
   */
  private static HtmlElement createHtmlElementsForChildControl(final Control<?, ?> childControl) {
    return HtmlElement.withTypeAndChildElement(HtmlElementTypeCatalog.DIV, childControl.getHtml());
  }
}
