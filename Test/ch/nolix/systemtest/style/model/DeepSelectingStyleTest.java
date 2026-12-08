/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.style.model;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.button.Button;
import ch.nolix.system.style.model.DeepSelectingStyle;
import ch.nolix.systemapi.control.button.ButtonRole;
import ch.nolix.systemapi.control.label.LabelRole;

/**
 * @author Silvan Wyss
 */
final class DeepSelectingStyleTest {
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

  @Test
  void testCase_selectsChildElements() {
    // setup
    final var testUnit = DeepSelectingStyle.EMPTY;

    // execute
    final var result = testUnit.selectsChildElements();

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_skipsChildElements() {
    // setup
    final var testUnit = DeepSelectingStyle.EMPTY;

    // execute
    final var result = testUnit.skipsChildElements();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_withAdditionalSelectorTokens() {
    // setup
    final var testUnit = //
    DeepSelectingStyle.EMPTY
      .withSelectorId("id")
      .withSelectorType(Button.class)
      .withAdditionalSelectorRoles(ButtonRole.CREATE_BUTTON, ButtonRole.DELETE_BUTTON)
      .withAdditionalSelectorTokens("token1", "token2")
      .withAttachingAttributes("BaseTextSize(20)", "BaseTextColor(Black)");

    // execute
    final var result = testUnit.withAdditionalSelectorTokens("token3", "token4");

    // verify
    assertThat(result.getSelectorId()).isEqualTo("id");
    assertThat(result.getSelectorType()).isEqualTo("Button");
    assertThat(result.getSelectorRoles()).containsExactly("CREATE_BUTTON", "DELETE_BUTTON");
    assertThat(result.getSelectorTokens()).containsExactlyEqualing("token1", "token2", "token3", "token4");
  }
}
