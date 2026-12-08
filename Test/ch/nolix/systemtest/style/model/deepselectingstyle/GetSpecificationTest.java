/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.style.model.deepselectingstyle;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.style.model.DeepSelectingStyle;
import ch.nolix.systemapi.control.label.LabelRole;

/**
 * @author Silvan Wyss
 */
final class GetSpecificationTest {
  @Test
  void testCase_getSpecification_whenHasSelectorIdAndContainsAttachingAttributes() {
    // setup
    final var testUnit = //
    DeepSelectingStyle.EMPTY
      .withSelectorId("selector_id")
      .withAttachingAttributes("BaseBorderThickness(1)", "BaseBackgroundColor(Anthrazit)");

    // execute
    final var specification = testUnit.getSpecification();

    // verify
    final var expectedStringRepresentation = //
    "DeepSelectingStyle(SelectorId(selector_id),AttachingAttribute(BaseBorderThickness(1)),AttachingAttribute(BaseBackgroundColor(Anthrazit)))";
    assertThat(specification).hasStringRepresentation(expectedStringRepresentation);
  }

  @Test
  void testCase_getSpecification_whenHasSelectorRoleAndContainsAttachingAttributes() {
    // setup
    final var testUnit = //
    DeepSelectingStyle.EMPTY
      .withAdditionalSelectorRoles(LabelRole.TITLE)
      .withAttachingAttributes("BaseTextSize(50)", "BaseTextColor(Black)");

    // execute
    final var specification = testUnit.getSpecification();

    // verify
    final var expectedStringRepresentation = //
    "DeepSelectingStyle(SelectorRole(TITLE),AttachingAttribute(BaseTextSize(50)),AttachingAttribute(BaseTextColor(Black)))";
    assertThat(specification).hasStringRepresentation(expectedStringRepresentation);
  }
}
