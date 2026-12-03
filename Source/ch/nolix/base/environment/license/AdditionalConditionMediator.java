/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.license;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.environment.license.IAdditionalConditionMediator;
import ch.nolix.baseapi.environment.license.ILicenseManagerUnit;
import ch.nolix.baseapi.environment.license.ILongMediator;

/**
 * @author Silvan Wyss
 */
public final class AdditionalConditionMediator implements IAdditionalConditionMediator {
  private final ILicenseManagerUnit parentLicenseManager;

  /**
   * Creates a new {@link AdditionalConditionMediator} with the given
   * parentLicenseManager.
   * 
   * @param parentLicenseManager
   */
  private AdditionalConditionMediator(final ILicenseManagerUnit parentLicenseManager) {
    Validator.assertThat(parentLicenseManager).thatIsNamed("parent LicenseManager").isNotNull();

    this.parentLicenseManager = parentLicenseManager;
  }

  /**
   * @param licenseManager
   * @return a new {@link AdditionalConditionMediator} for the given
   *         licenseManager
   */
  public static AdditionalConditionMediator forLicenseManager(final ILicenseManagerUnit licenseManager) {
    return new AdditionalConditionMediator(licenseManager);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ILongMediator andWhen(final long value) {
    return LongMediator.forLicenseManagerAndValue(parentLicenseManager, value);
  }
}
