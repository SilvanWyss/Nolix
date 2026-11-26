/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.license;

import ch.nolix.baseapi.attribute.mandatoryattribute.NameHolder;
import ch.nolix.baseapi.environment.license.Feature;

/**
 * A {@link AbstractFeature} can be required for certain functionalities.
 *
 * @author Silvan Wyss
 */
public abstract class AbstractFeature implements Feature, NameHolder {
  /**
   * {@inheritDoc}
   */
  @Override
  public final String getName() {
    return getClass().getName();
  }
}
