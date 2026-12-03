/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.web.htmlmodel.HtmlAttribute;
import ch.nolix.base.web.htmlmodel.HtmlElement;
import ch.nolix.baseapi.web.htmlcatalog.HtmlAttributeNameCatalog;
import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.baseapi.web.htmlmodel.IHtmlElement;
import ch.nolix.systemapi.webgui.main.ILayer;
import ch.nolix.systemapi.webgui.main.IWebGui;

/**
 * @author Silvan Wyss
 */
public final class WebGuiHtmlBuilder {
  /**
   * Prevents that an instance of the {@link WebGuiHtmlBuilder} can be created.
   */
  private WebGuiHtmlBuilder() {
  }

  /**
   * @param webGui
   * @return a new {@link IHtmlElement} for the given webGui
   */
  public static IHtmlElement createHtmlForWebGui(final IWebGui<?> webGui) {
    final var type = HtmlElementTypeCatalog.DIV;
    final var idAttribute = HtmlAttribute.withNameAndValue(HtmlAttributeNameCatalog.ID, "root");
    final var attributes = ImmutableList.withElements(idAttribute);
    final var elements = webGui.getStoredLayers().to(ILayer::getHtml);

    return HtmlElement.withTypeAndAttributesAndChildElements(type, attributes, elements);
  }
}
