/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.tabcontainer;

import ch.nolix.base.web.htmlmodel.HtmlElement;
import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.baseapi.web.htmlmodel.IHtmlElement;
import ch.nolix.systemapi.control.tabcontainer.ITabContainer;
import ch.nolix.systemapi.webgui.controltool.IControlHtmlBuilder;

/**
 * @author Silvan Wyss
 */
public final class TabContainerHtmlBuilder implements IControlHtmlBuilder<ITabContainer> {
  /**
   * {@inheritDoc}
   */
  @Override
  public IHtmlElement createHtmlElementForControl(final ITabContainer control) {
    final var tabContainer = (TabContainer) control;
    final var rootVerticalStack = tabContainer.getStoredRootVerticalStack();
    final var rootVerticalStackHtml = rootVerticalStack.getHtml();

    return HtmlElement.withTypeAndChildElements(HtmlElementTypeCatalog.DIV, rootVerticalStackHtml);
  }
}
