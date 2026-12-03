/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.web.htmlmodel.HtmlAttribute;
import ch.nolix.base.web.htmlmodel.HtmlElement;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.web.htmlcatalog.HtmlAttributeNameCatalog;
import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.baseapi.web.htmlmodel.IHtmlAttribute;
import ch.nolix.baseapi.web.htmlmodel.IHtmlElement;
import ch.nolix.systemapi.webgui.main.ILayer;

/**
 * @author Silvan Wyss
 */
public final class LayerHtmlBuilder {
  /**
   * Prevents that an instance of the {@link LayerHtmlBuilder} can be created.
   */
  private LayerHtmlBuilder() {
  }

  /**
   * @param layer
   * @return a new {@link IHtmlElement} for the given layer
   */
  public static IHtmlElement getHtmlElementForLayer(final ILayer layer) {
    return //
    HtmlElement.withTypeAndAttributesAndChildElements(
      HtmlElementTypeCatalog.DIV,
      getHtmlAttributesForLayer(layer),
      getHtmlChildElementsForLayer(layer));
  }

  /**
   * @param layer
   * @return the HTML attributes of the given layer
   */
  private static ExtendedIterable<IHtmlAttribute> getHtmlAttributesForLayer(final ILayer layer) {
    final var idHtmlAttribute = createIdHtmlAttributeForLayer(layer);

    return ImmutableList.withElements(idHtmlAttribute);
  }

  /**
   * @param layer
   * @return a new id {@link IHtmlAttribute} for the given layer
   */
  public static IHtmlAttribute createIdHtmlAttributeForLayer(final ILayer layer) {
    return HtmlAttribute.withNameAndValue(HtmlAttributeNameCatalog.ID, layer.getInternalId());
  }

  /**
   * @param layer
   * @return the HTML child elements of the given layer
   */
  private static ExtendedIterable<IHtmlElement> getHtmlChildElementsForLayer(final ILayer layer) {
    if (layer.isEmpty()) {
      return ImmutableList.createEmpty();
    }

    return ImmutableList.withElements(getContentHtmlElementForLayer(layer));
  }

  /**
   * @param layer
   * @return the HTML element of the root control of the given layer
   */
  private static IHtmlElement getContentHtmlElementForLayer(final ILayer layer) {
    return layer.getStoredRootControl().getHtml();
  }
}
