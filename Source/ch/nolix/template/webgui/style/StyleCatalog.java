/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.template.webgui.style;

import ch.nolix.systemapi.style.model.IStyle;
import ch.nolix.template.webgui.colormode.ColorModeCatalog;
import ch.nolix.template.webgui.shapemode.ShapeModeCatalog;

/**
 * Of the {@link StyleCatalog} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class StyleCatalog {
  public static final IStyle DARK_EDGE_STYLE = ShapeModeCatalog.EDGE_STYLE.withStyle(ColorModeCatalog.DARK_MODE);

  public static final IStyle PARCHMENT_EDGE_STYLE = //
  ShapeModeCatalog.EDGE_STYLE.withStyle(ColorModeCatalog.PARCHMENT_MODE);

  /**
   * Prevents that an instance of the {@link StyleCatalog} can be created.
   */
  private StyleCatalog() {
  }
}
