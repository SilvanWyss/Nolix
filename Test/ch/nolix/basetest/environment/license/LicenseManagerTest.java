/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.environment.license;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.Objects;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.environment.license.AbstractFeature;
import ch.nolix.base.environment.license.AbstractLicense;
import ch.nolix.base.environment.license.LicenseManager;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;

/**
 * @author Silvan Wyss
 */
final class LicenseManagerTest {
  private static final class TestLicense extends AbstractLicense {
    @Override
    protected boolean acceptsRefinedKey(String key) {
      return Objects.equals(key, "00000000");
    }
  }

  // This class must be public that it can be processed by reflection.
  public static final class TestFeature extends AbstractFeature {
    /**
     * {@inheritDoc}
     */
    @Override
    public ExtendedIterable<Class<?>> getAuthorizedLicenseTypes() {
      return LinkedList.withElement(TestLicense.class);
    }
  }

  @Test
  void testCase_requireFeature_whenLicenseIsNotThere() {
    // execute & verify
    assertThatRunning(() -> LicenseManager.requireFeature(TestFeature.class)).throwsException();
  }

  @Test
  void testCase_requireFeature_whenLicenseIsThere() {
    // setup
    final var testLicense = new TestLicense();
    testLicense.activateWithKey("0000-0000");
    LicenseManager.addLicense(testLicense);

    // execute & verify
    assertThatRunning(() -> LicenseManager.requireFeature(TestFeature.class)).doesNotThrowException();

    // cleanup
    LicenseManager.removeLicense(testLicense);
  }
}
