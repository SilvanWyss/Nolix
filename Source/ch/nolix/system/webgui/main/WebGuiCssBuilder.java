/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.web.cssmodel.Css;
import ch.nolix.base.web.cssmodel.CssProperty;
import ch.nolix.base.web.cssmodel.CssRule;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.web.csscatalog.CssPropertyNameCatalog;
import ch.nolix.baseapi.web.cssmodel.ICssRule;
import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.systemapi.webgui.main.ILayer;
import ch.nolix.systemapi.webgui.main.IWebGui;

/**
 * @author Silvan Wyss
 */
public final class WebGuiCssBuilder {
  /**
   * Prevents that an instance of the {@link WebGuiCssBuilder} can be created.
   */
  private WebGuiCssBuilder() {
  }

  /**
   * @param webGui
   * @return a new {@link Css} for the given webGui
   */
  public static Css createCssForWebGui(final IWebGui<?> webGui) {
    final ILinkedList<ICssRule> cssRules = LinkedList.createEmpty();

    fillUpCssRulesOfWebGuiIntoList(webGui, cssRules);

    return Css.withRules(cssRules);
  }

  /**
   * Adds the CSS rules of the given webGui to the given cssRules.
   * 
   * @param webGui
   * @param cssRules
   */
  private static void fillUpCssRulesOfWebGuiIntoList(
    final IWebGui<?> webGui,
    final ILinkedList<ICssRule> cssRules) {
    cssRules.addAtEnd(
      CssRule.withSelectorAndProperties(
        HtmlElementTypeCatalog.BODY,
        ImmutableList.withElements(CssProperty.withNameAndValue(CssPropertyNameCatalog.MARGIN, "0px"))));

    cssRules.addAtEnd(
      CssRule.withSelectorAndProperties(
        "#root",
        CssProperty.withNameAndValue(CssPropertyNameCatalog.MIN_HEIGHT, "100vh")));

    if (webGui.hasBackground()) {
      cssRules.addAtEnd(
        CssRule.withSelectorAndProperties(
          "#root",
          webGui.getBackground().toCssProperties()));
    }

    fillUpCssRulesOfLayersOfWebGuiIntoList(webGui, cssRules);
  }

  /**
   * Adds the CSS rules of the layers of the given webGui to the given cssRules.
   * 
   * @param webGui
   * @param cssRules
   */
  private static void fillUpCssRulesOfLayersOfWebGuiIntoList(
    final IWebGui<?> webGui,
    final ILinkedList<ICssRule> cssRules) {
    for (final var l : webGui.getStoredLayers()) {
      fillUpCssRulesOfLayerIntoList(l, cssRules);
    }
  }

  /**
   * Adds the CSS rules of the given layer and of its controls to the given
   * cssRules.
   * 
   * @param layer
   * @param cssRules
   */
  private static void fillUpCssRulesOfLayerIntoList(final ILayer layer, final ILinkedList<ICssRule> cssRules) {
    cssRules.addAtEnd(layer.getCssRule());

    for (final var c : layer.getStoredStructureControls()) {
      cssRules.addAtEnd(c.getCssRules());
    }
  }
}
