/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.webapplication.basewebclientprotocol;

/**
 * @author Silvan Wyss
 */
public final class RequestProtocol {
  public static final String GET_COOKIE_VALUE_BY_COOKIE_NAME = "GetCookieValueByCookieName";

  public static final String GET_TEXT_FROM_CLIPBOARD = "GetTextFromClipboard";

  public static final String GET_URL_PARARAMETER_VALUE = "GetURLParameterValueByURLParameterName";

  /**
   * Prevents that an instance of the {@link RequestProtocol} can be created.
   */
  private RequestProtocol() {
  }
}
