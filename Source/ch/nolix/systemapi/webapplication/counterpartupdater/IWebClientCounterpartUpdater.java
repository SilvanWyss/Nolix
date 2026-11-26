/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.webapplication.counterpartupdater;

import ch.nolix.systemapi.webgui.main.IWebGui;

/**
 * @author Silvan Wyss
 */
public interface IWebClientCounterpartUpdater {
  /**
   * Updates the counterpart from the given webGui.
   * 
   * @param webGui
   */
  void updateCounterpartFromWebGui(IWebGui<?> webGui);
}
