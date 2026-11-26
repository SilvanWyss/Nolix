/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.webapplication.counterpartupdater;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.webgui.main.Control;

/**
 * @author Silvan Wyss
 */
public interface IWebClientPartialCounterpartUpdater {
  /**
   * Updates the given control on the counterpart.
   * 
   * @param control
   * @param updateConstellationOrStyle
   */
  void updateControlOnCounterpart(Control<?, ?> control, boolean updateConstellationOrStyle);

  /**
   * Updates the given controls on the counterpart.
   * 
   * @param controls
   * @param updateConstellationOrStyle
   */
  void updateControlsOnCounterpart(
    ExtendedIterable<Control<?, ?>> controls,
    boolean updateConstellationOrStyle);
}
