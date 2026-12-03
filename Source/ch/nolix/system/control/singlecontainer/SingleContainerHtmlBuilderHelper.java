/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.singlecontainer;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.web.htmlmodel.IHtmlElement;
import ch.nolix.systemapi.control.singlecontainer.ISingleContainer;

/**
 * @author Silvan Wyss
 */
public final class SingleContainerHtmlBuilderHelper {
  /**
   * Prevents that an instance of the {@link SingleContainerHtmlBuilderHelper} can
   * be created.
   */
  private SingleContainerHtmlBuilderHelper() {
  }

  /**
   * @param singleContainer
   * @return new HTML elements for the child controls of the given singleContainer
   */
  public static ExtendedIterable<IHtmlElement> createHtmlElementsForChildControlsOfSingleContainer(
    final ISingleContainer singleContainer) {
    if (singleContainer.containsAny()) {
      return ImmutableList.withElements(singleContainer.getStoredControl().getHtml());

    }

    return ImmutableList.createEmpty();
  }
}
