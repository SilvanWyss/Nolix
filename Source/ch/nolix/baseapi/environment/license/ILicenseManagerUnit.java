/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.environment.license;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotContainElementException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
public interface ILicenseManagerUnit {
  /**
   * Creates and adds a new {@link License} of the given licenseType to the
   * current {@link ILicenseManagerUnit}
   * 
   * @param licenseType
   * @param <L>         is the given licenseType
   * @return the current {@link ILicenseManagerUnit}
   * @throws RuntimeException if the given licenseType is null
   * @throws RuntimeException if if there was not found a file with the key for a
   *                          License of the given licenseType
   * @throws RuntimeException if the given licenseType does not contain a
   *                          constructor with 1 {@link String} parameter
   * @throws RuntimeException if the found key is not valid
   * @throws RuntimeException if the current {@link ILicenseManagerUnit} does
   *                          contain already a {@link License} of the given
   *                          licenseType
   */
  <L extends License> ILicenseManagerUnit addLicense(Class<L> licenseType);

  /**
   * Adds the given license to the current {@link ILicenseManagerUnit}.
   * 
   * @param license
   * @return the current {@link ILicenseManagerUnit}
   * @throws RuntimeException if the given license is null
   * @throws RuntimeException if the given license is not activated
   * @throws RuntimeException if the current {@link ILicenseManagerUnit} contains
   *                          already a {@link License} of the type the given
   *                          license is
   */
  ILicenseManagerUnit addLicense(License license);

  /**
   * @param featureType
   * @param <F>         is the given featureType
   * @return true if the current {@link ILicenseManagerUnit} contains a
   *         {@link Feature} of the given featureType, false otherwise
   */
  <F extends Feature> boolean containsFeature(Class<F> featureType);

  /**
   * @param licenseType
   * @param <L>         is the given licenseType
   * @return true if the current {@link ILicenseManagerUnit} contains a
   *         {@link License} of the given licenseType, false otherwise
   */
  <L extends License> boolean containsLicense(Class<L> licenseType);

  /**
   * @return the types of the licenses of the current {@link ILicenseManagerUnit}
   */
  ExtendedIterable<Class<?>> getLicenseTypes();

  /**
   * Removes the given license from the current {@link ILicenseManagerUnit}.
   * 
   * @param license
   * @throws ArgumentDoesNotContainElementException if the current
   *                                                {@link ILicenseManagerUnit}
   *                                                does not contain the given
   *                                                license
   */
  void removeLicense(License license);

  /**
   * Requires the current {@link ILicenseManagerUnit} to contain a {@link Feature}
   * of the given featureType.
   * 
   * @param featureType
   * @param <F>         is the given featureType
   * @return the current {@link ILicenseManagerUnit}
   * @throws ArgumentDoesNotHaveAttributeException if the current
   *                                               {@link ILicenseManagerUnit}
   *                                               does not contain a
   *                                               {@link Feature} of the given
   *                                               featureType
   */
  <F extends Feature> ILicenseManagerUnit requireFeature(Class<F> featureType);

  /**
   * @param value
   * @return a new {@link ILongMediator} for the given value
   */
  ILongMediator when(long value);
}
