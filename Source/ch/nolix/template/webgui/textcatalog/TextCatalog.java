/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.template.webgui.textcatalog;

/**
 * Of the {@link TextCatalog} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class TextCatalog {
  public static final String OK = "Ok";

  /**
   * Prevents that an instance of the {@link TextCatalog} can be created.
   */
  private TextCatalog() {
  }
}
