/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.unionarchitecturetest;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;

/**
 * @author Silvan Wyss
 */
final class TestMethodsTest {
  private static final JavaClasses TEST_UNIT = new ClassFileImporter().importPackages("ch.nolix..");

  @Test
  void testCase_packageVisibleMethodsInTestClassesHaveAJunitAnnotation() {
    // setup
    final var rule = //
    ArchRuleDefinition
      .methods()
      .that()
      .areDeclaredInClassesThat()
      .haveSimpleNameEndingWith("Test")
      .and()
      .arePackagePrivate()
      .should()
      .beAnnotatedWith(Test.class)
      .orShould()
      .beAnnotatedWith(ParameterizedTest.class)
      .orShould()
      .beAnnotatedWith(AfterEach.class);

    // execute & verify
    rule.check(TEST_UNIT);
  }
}
