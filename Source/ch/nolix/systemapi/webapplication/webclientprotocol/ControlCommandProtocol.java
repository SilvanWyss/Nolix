/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.webapplication.webclientprotocol;

/**
 * @author Silvan Wyss
 */
public final class ControlCommandProtocol {
  public static final String RUN_HTML_EVENT = "RunHTMLEvent";

  public static final String SET_FILE = "SetFile";

  /**
   * Prevents that an instance of the {@link ControlCommandProtocol} can be
   * created.
   */
  private ControlCommandProtocol() {
  }
}
