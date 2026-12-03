/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.horizontalstack;

import ch.nolix.system.control.linearcontainer.AbstractLinearContainerStyle;
import ch.nolix.systemapi.control.horizontalstack.IHorizontalStackStyle;

/**
 * @author Silvan Wyss
 */
public final class HorizontalStackStyle // NOSONAR: A HorizontalStackStyle is a LinearContainerStyle.
extends AbstractLinearContainerStyle<IHorizontalStackStyle>
implements IHorizontalStackStyle {
  /**
   * Creates a new {@link HorizontalStackStyle}.
   */
  public HorizontalStackStyle() {
    initialize();
  }
}
