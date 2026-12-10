/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.license;

import java.lang.reflect.InvocationTargetException;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.environment.filesystem.FolderAccessor;
import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.environment.license.Feature;
import ch.nolix.baseapi.environment.license.ILicenseManagerUnit;
import ch.nolix.baseapi.environment.license.ILongMediator;
import ch.nolix.baseapi.environment.license.License;
import ch.nolix.baseapi.environment.nolixenvironment.NolixDirectoryAndFileCatalog;
import ch.nolix.baseapi.errorcontrol.generalexception.GeneralException;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * A {@link LicenseManagerUnit} contains {@link License}s.
 * 
 * @author Silvan Wyss
 */
public final class LicenseManagerUnit implements ILicenseManagerUnit {
  private static final LicenseValidator LICENSE_VALIDATOR = new LicenseValidator();

  private final LinkedList<License> licenses = LinkedList.createEmpty();

  /**
   * {@inheritDoc}
   */
  @Override
  public <L extends License> ILicenseManagerUnit addLicense(final Class<L> licenseType) {
    final var key = readKeyFromLicenseFile(licenseType);

    final var license = ReflectionTool.createInstanceFromDefaultConstructorOfClass(licenseType);
    license.activateWithKey(key);

    addLicense(license);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ILicenseManagerUnit addLicense(final License license) {
    // Asserts that the given license is not null.
    Validator.assertThat(license).thatIsNamed(LowerCaseVariableNameCatalog.LICENSE).isNotNull();

    // Asserts that the given license is activated.
    LICENSE_VALIDATOR.assertIsActivated(license);

    // Handles the case that the current LicenseManager
    // does not contain already a License of the type the given license is.
    if (!containsLicense(license.getClass())) {
      licenses.addAtEnd(license);
    }

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <F extends Feature> boolean containsFeature(final Class<F> featureType) {
    try {
      final var feature = featureType.getConstructor().newInstance();
      return feature.getAuthorizedLicenseTypes().containsAny(getLicenseTypes());
    } catch (final
    InstantiationException
    | IllegalAccessException
    | IllegalArgumentException
    | InvocationTargetException
    | NoSuchMethodException
    | SecurityException exception) {
      throw WrapperException.forError(exception);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <L extends License> boolean containsLicense(final Class<L> licenseType) {
    return licenses.containsMatching(l -> l.getClass() == licenseType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<Class<?>> getLicenseTypes() {
    return licenses.to(License::getClass);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeLicense(final License license) {
    licenses.removeStrictlyFirstOccurrenceOf(license);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <F extends Feature> ILicenseManagerUnit requireFeature(final Class<F> featureType) {
    // Asserts that the current LicenseManager contains a feature of the given
    // featureType.
    if (!containsFeature(featureType)) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, featureType.getSimpleName());
    }

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ILongMediator when(final long value) {
    return LongMediator.forLicenseManagerAndValue(this, value);
  }

  /**
   * @param licenseType
   * @param <L>         is the given licenseType
   * @return the key of the license of the given licenseType from the license
   *         file. The license file is on the local computer
   * @throws RuntimeException if the given licenseType is null
   */
  private <L extends License> String readKeyFromLicenseFile(final Class<L> licenseType) {
    // Asserts that the given licenseType is not null.
    Validator.assertThat(licenseType).thatIsNamed(LowerCaseVariableNameCatalog.TYPE).isNotNull();

    return readKeyFromLicenseFile(licenseType.getName());
  }

  /**
   * @param licenseName
   * @return the key of the license with the given licenseName from the license
   *         file. The license file is on the local computer
   * @throws RuntimeException if there does not exist a license file with the key
   *                          for the license with the given licenseName
   */
  private String readKeyFromLicenseFile(final String licenseName) {
    try {
      return //
      FolderAccessor.forFolderPath(NolixDirectoryAndFileCatalog.NOLIX_CONFIGURATION_FILE_PATH)
        .readFile(licenseName + "." + LicenseEnvironment.LICENSE_FILE_EXTENSION);
    } catch (final Throwable _) { // NOSONAR: All Throwable must be caught.
      throw //
      GeneralException.withErrorMessage(
        "There does not exist a license file with the key for the License '" + licenseName + "'");
    }
  }
}
