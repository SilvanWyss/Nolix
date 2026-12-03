/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webapplication.refreshqueue;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.systemapi.webapplication.refreshqueue.IUpdateTicket;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.main.IWebGui;

/**
 * @author Silvan Wyss
 */
public final class UpdateTicket implements IUpdateTicket {
  private final boolean updateConstellationOrStyle;

  private final IWebGui<?> webGui;

  private final ImmutableList<Control<?, ?>> controls;

  /**
   * Creates a new {@link UpdateTicket} with the given webGui and
   * updateConstellationOrStyle.
   * 
   * @param webGui
   * @param updateConstellationOrStyle
   */
  private UpdateTicket(final IWebGui<?> webGui, final boolean updateConstellationOrStyle) {
    Validator.assertThat(webGui).thatIsNamed(IWebGui.class).isNotNull();

    this.updateConstellationOrStyle = updateConstellationOrStyle;
    this.webGui = webGui;
    controls = null;
  }

  /**
   * Creates a new {@link UpdateTicket} with the given controls and
   * updateConstellationOrStyle.
   * 
   * @param controls
   * @param updateConstellationOrStyle
   */
  private UpdateTicket(final ExtendedIterable<Control<?, ?>> controls, final boolean updateConstellationOrStyle) {
    this.updateConstellationOrStyle = updateConstellationOrStyle;
    webGui = null;
    this.controls = ImmutableList.fromIterable(controls);
  }

  /**
   * @param controls
   * @param updateConstellationOrStyle
   * @return a new {@link UpdateTicket} for the given controls
   */
  public static UpdateTicket forControls(
    final ExtendedIterable<Control<?, ?>> controls,
    final boolean updateConstellationOrStyle) {
    return new UpdateTicket(controls, updateConstellationOrStyle);
  }

  /**
   * @param webGui
   * @param updateConstellationOrStyle
   * @return a new {@link UpdateTicket} for the given webGui
   */
  public static UpdateTicket forWebGui(
    final IWebGui<?> webGui,
    final boolean updateConstellationOrStyle) {
    return new UpdateTicket(webGui, updateConstellationOrStyle);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<Control<?, ?>> getStoredControls() {
    assertIsForSpecificControls();

    return controls;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IWebGui<?> getStoredWebGui() {
    assertIsForWholeWebGui();

    return webGui;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isForSpecificControls() {
    return !isForWholeWebGui();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isForWholeWebGui() {
    return webGui != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean shouldUpdateConstellationOrStyle() {
    return updateConstellationOrStyle;
  }

  /**
   * @throws RuntimeException if the current {@link UpdateTicket} is not for
   *                          specific controls
   */
  private void assertIsForSpecificControls() {
    if (!isForSpecificControls()) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "is not for specifici controls");
    }
  }

  /**
   * @throws RuntimeException if the current {@link UpdateTicket} is not for the
   *                          whole web GUI
   */
  private void assertIsForWholeWebGui() {
    if (!isForWholeWebGui()) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "is not for whole web GUI");
    }
  }
}
