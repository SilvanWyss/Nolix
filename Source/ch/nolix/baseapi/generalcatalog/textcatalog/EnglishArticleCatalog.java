/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.generalcatalog.textcatalog;

/**
 * The {@link EnglishArticleCatalog} provides English articles.
 * 
 * Of the {@link EnglishArticleCatalog} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class EnglishArticleCatalog {
  public static final String A = "a";

  public static final String AN = "an";

  /**
   * Prevents that an instance of the {@link EnglishArticleCatalog} can be
   * created.
   */
  private EnglishArticleCatalog() {
  }
}
