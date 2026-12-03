/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.foundation.resource;

/**
 * @author Silvan Wyss
 */
public final class ResourcePathCatalog {
  public static final String NOLIX_ICON = "icon/nolix_icon.png";

  public static final String NOLIX_JS = "script/nolix.js";

  public static final String REQUIRE_JS = "script/require_js.js";

  /**
   * Prevents that an instance of the {@link ResourcePathCatalog} can be
   * created.
   */
  private ResourcePathCatalog() {
  }
}
