/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.webapplication.webclientprotocol;

/**
 * @author Silvan Wyss
 */
public final class ObjectProtocol {
  public static final String CONTROL_BY_INTERNAL_ID = "ControlByFixedId";

  public static final String GUI = "GUI";

  /**
   * Prevents that an instance of the {@link ObjectProtocol} can be created.
   */
  private ObjectProtocol() {
  }
}
