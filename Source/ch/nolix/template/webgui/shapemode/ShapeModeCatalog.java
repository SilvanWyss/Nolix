/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.template.webgui.shapemode;

import ch.nolix.system.style.model.Style;
import ch.nolix.systemapi.style.model.IStyle;

/**
 * Of the {@link ShapeModeCatalog} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class ShapeModeCatalog {
  public static final IStyle EDGE_STYLE = //
  Style.EMPTY
    .withAdditionalSubStyles(
      EdgeModeSubStyleCatalog.DIALOG_LAYER_STYLE,
      EdgeModeSubStyleCatalog.DIALOG_CONTAINER_STYLE,
      EdgeModeSubStyleCatalog.FOOTER_CONTAINER_STYLE,
      EdgeModeSubStyleCatalog.GRID_STYLE,
      EdgeModeSubStyleCatalog.HEADER_CONTAINER_STYLE,
      EdgeModeSubStyleCatalog.LINEAR_CONTAINER_STYLE,
      EdgeModeSubStyleCatalog.MAIN_CONTENT_CONTAINER_STYLE,
      EdgeModeSubStyleCatalog.OVERALL_CONTAINER_STYLE,
      EdgeModeSubStyleCatalog.BUTTON_STYLE,
      EdgeModeSubStyleCatalog.DROPDOWN_MENU_STYLE,
      EdgeModeSubStyleCatalog.LEVEL1_HEADER_STYLE,
      EdgeModeSubStyleCatalog.TEXT_BOX_STYLE,
      EdgeModeSubStyleCatalog.TITLE_STYLE);

  /**
   * Prevents that an instance of the {@link ShapeModeCatalog} can be created.
   */
  private ShapeModeCatalog() {
  }
}
