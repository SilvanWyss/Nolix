/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.control.itemmenu;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.control.itemmenu.ItemMenuItem;
import ch.nolix.systemapi.control.itemmenu.IItemMenu;
import ch.nolix.systemapi.control.itemmenu.IItemMenuItem;
import ch.nolix.systemapi.control.itemmenu.IItemMenuStyle;
import ch.nolix.systemtest.webgui.main.ControlTest;

/**
 * @author Silvan Wyss
 * @param <M> the type of the {@link IItemMenu}s of a {@link ItemMenuTest}
 * @param <S> the type of the {@link IItemMenuStyle}s of the {@link IItemMenu}s
 *            of a {@link ItemMenuTest}
 */
public abstract class ItemMenuTest<M extends IItemMenu<M, S>, S extends IItemMenuStyle<S>> extends ControlTest<M> {
  @Test
  final void testCase_addItemWithIdAndText() {
    // setup
    final M testUnit = createTestUnit();

    // setup verification
    assertThat(testUnit.isEmpty()).isTrue();

    // execute
    testUnit
      .addItemWithIdAndText("my_id1", "my_text1")
      .addItemWithIdAndText("my_id2", "my_text2")
      .addItemWithIdAndText("my_id3", "my_text3");

    // verify
    assertThat(testUnit.getStoredItems()).containsExactlyEqualing(
      ItemMenuItem.withIdAndText("my_id1", "my_text1"),
      ItemMenuItem.withIdAndText("my_id2", "my_text2"),
      ItemMenuItem.withIdAndText("my_id3", "my_text3"));
  }

  @Test
  final void testCase_addItemWithText() {
    // setup
    final M testUnit = createTestUnit();

    // setup verification
    assertThat(testUnit.isEmpty()).isTrue();

    // execute
    testUnit.addItems("my_text1", "my_text2", "my_text3", "my_text4");

    // verify
    assertThat(testUnit.getStoredItems().getViewOf(IItemMenuItem::getText))
      .containsExactlyEqualing("my_text1", "my_text2", "my_text3", "my_text4");
  }

  @Test
  final void testCase_creation() {
    // setup
    final M testUnit = createTestUnit();

    // setup verification
    assertThat(testUnit.isEmpty()).isTrue();
    assertThat(testUnit.containsSelectedItem()).isFalse();
  }

  @Test
  final void testCase_selectItemById_whenContainsItemWithGivenId() {
    // setup
    final var item = ItemMenuItem.withIdAndText("my_id2", "my_text2");
    final M testUnit = createTestUnit()
      .addItems(
        ItemMenuItem.withIdAndText("my_id1", "my_text1"),
        item,
        ItemMenuItem.withIdAndText("my_id3", "my_text3"));

    // setup verification
    assertThat(item.isSelected()).isFalse();

    // execute
    testUnit.selectItemById("my_id2");

    // verify
    assertThat(item.isSelected());
  }
}
