/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.license;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.environment.license.Feature;
import ch.nolix.baseapi.environment.license.IAdditionalConditionMediator;
import ch.nolix.baseapi.environment.license.IConditionMediator;
import ch.nolix.baseapi.environment.license.ILicenseManagerUnit;

/**
 * @author Silvan Wyss
 */
public final class ConditionMediator implements IConditionMediator {
  private final ILicenseManagerUnit parentLicenseManager;

  private final boolean condition;

  /**
   * Creates a new {@link ConditionMediator} with the given parentLicenseManager
   * and condition.
   * 
   * @param parentLicenseManager
   * @param condition
   */
  private ConditionMediator(final ILicenseManagerUnit parentLicenseManager, final boolean condition) {
    Validator.assertThat(parentLicenseManager).thatIsNamed("parent LicenseManager").isNotNull();

    this.parentLicenseManager = parentLicenseManager;
    this.condition = condition;
  }

  /**
   * @param licenseManager
   * @param condition
   * @return a new {@link ConditionMediator} for the given licenseManager and
   *         condition
   */
  public static ConditionMediator forLicenseManagerAndCondition(final ILicenseManagerUnit licenseManager,
    final boolean condition) {
    return new ConditionMediator(licenseManager, condition);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <F extends Feature> IAdditionalConditionMediator thenRequireFeature(final Class<F> type) {
    if (condition) {
      parentLicenseManager.requireFeature(type);
    }

    return AdditionalConditionMediator.forLicenseManager(parentLicenseManager);
  }
}
