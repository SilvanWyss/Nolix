/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.license;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.environment.license.IConditionMediator;
import ch.nolix.baseapi.environment.license.ILicenseManagerUnit;
import ch.nolix.baseapi.environment.license.ILongMediator;

/**
 * @author Silvan Wyss
 */
public final class LongMediator implements ILongMediator {
  private final ILicenseManagerUnit parentLicenseManager;

  private final long memberValue;

  /**
   * Creates a new {@link LongMediator} with the given parentLicenseManager and
   * value.
   * 
   * @param parentLicenseManager
   * @param value
   */
  private LongMediator(final ILicenseManagerUnit parentLicenseManager, final long value) {
    Validator.assertThat(parentLicenseManager).thatIsNamed("parent LicenseManager").isNotNull();

    this.parentLicenseManager = parentLicenseManager;
    memberValue = value;
  }

  /**
   * @param parentLicenseManager
   * @param value
   * @return a new {@link LongMediator} for the given parentLicenseManager and
   *         value
   */
  public static LongMediator forLicenseManagerAndValue(
    final ILicenseManagerUnit parentLicenseManager,
    final long value) {
    return new LongMediator(parentLicenseManager, value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IConditionMediator isBiggerThan(final long value) {
    return ConditionMediator.forLicenseManagerAndCondition(parentLicenseManager, memberValue > value);
  }
}
