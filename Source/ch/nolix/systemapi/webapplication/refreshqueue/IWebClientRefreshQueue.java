/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.webapplication.refreshqueue;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.main.IWebGui;

/**
 * @author Silvan Wyss
 */
public interface IWebClientRefreshQueue {
  /**
   * Enqueues an update of the given control on the counterpart.
   * 
   * @param control
   * @param updateConstellationOrStyle
   */
  void updateControlOnCounterpart(
    Control<?, ?> control,
    boolean updateConstellationOrStyle);

  /**
   * Enqueues an update of the given controls on the counterpart.
   * 
   * @param controls
   * @param updateConstellationOrStyle
   */
  void updateControlsOnCounterpart(
    ExtendedIterable<Control<?, ?>> controls,
    boolean updateConstellationOrStyle);

  /**
   * Enqueues an update of the given webGui on the counterpart.
   * 
   * @param webGui
   * @param updateConstellationOrStyle
   */
  void updateWebGuiOfCounterpart(
    IWebGui<?> webGui,
    boolean updateConstellationOrStyle);
}
