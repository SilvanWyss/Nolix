/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.template.webgui.textcatalog;

/**
 * Of the {@link SentenceCatalog} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class SentenceCatalog {
  public static final String ENTER_VALUE = "Enter value.";

  public static final String THIS_PAGE_USES_COOKIES = "This page uses cookies.";

  /**
   * Prevents that an instance of the {@link SentenceCatalog} can be created.
   */
  private SentenceCatalog() {
  }
}
