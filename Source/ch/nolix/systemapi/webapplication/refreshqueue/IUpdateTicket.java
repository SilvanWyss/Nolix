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
public interface IUpdateTicket {
  /**
   * @return the controls of the current {@link IUpdateTicket}
   */
  ExtendedIterable<Control<?, ?>> getStoredControls();

  /**
   * @return the web GUI of the current {@link IUpdateTicket}
   */
  IWebGui<?> getStoredWebGui();

  /**
   * @return true if the current {@link IUpdateTicket} is for specific controls,
   *         false otherwise
   */
  boolean isForSpecificControls();

  /**
   * @return true if the current {@link IUpdateTicket} is for a whole web GUI,
   *         false otherwise
   */
  boolean isForWholeWebGui();

  /**
   * @return true if the current {@link IUpdateTicket} should update the
   *         constellation or style, false otherwise
   */
  boolean shouldUpdateConstellationOrStyle();
}
