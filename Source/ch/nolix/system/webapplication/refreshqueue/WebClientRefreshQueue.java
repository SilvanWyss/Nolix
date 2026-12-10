/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webapplication.refreshqueue;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.document.chainednode.ChainedNode;
import ch.nolix.baseapi.errorcontrol.generalexception.GeneralException;
import ch.nolix.system.webapplication.counterpartupdater.WebClientCounterpartUpdater;
import ch.nolix.system.webapplication.counterpartupdater.WebClientPartialCounterpartUpdater;
import ch.nolix.systemapi.webapplication.refreshqueue.IWebClientRefreshQueue;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.main.IWebGui;

/**
 * @author Silvan Wyss
 */
public final class WebClientRefreshQueue implements IWebClientRefreshQueue {
  private final BooleanSupplier openStateRequestable;

  private final Consumer<ExtendedIterable<? extends ChainedNode>> counterpartRunner;

  private boolean updatingCounterpart;

  private UpdateTicket memberUpdateTicket;

  /**
   * Creates a new {@link WebClientRefreshQueue} with the given counterpartRunner
   * and openStateRequestable.
   * 
   * @param counterpartRunner
   * @param openStateRequestable
   */
  private WebClientRefreshQueue(
    final Consumer<ExtendedIterable<? extends ChainedNode>> counterpartRunner,
    final BooleanSupplier openStateRequestable) {
    Validator.assertThat(openStateRequestable).thatIsNamed("open state requestable").isNotNull();
    Validator.assertThat(counterpartRunner).thatIsNamed("counterpart runner").isNotNull();

    this.openStateRequestable = openStateRequestable;
    this.counterpartRunner = counterpartRunner;
  }

  /**
   * @param counterpartRunner
   * @param openStateRequester
   * @return a new {@link WebClientRefreshQueue} with the given counterpartRunner
   *         and openStateRequester
   */
  public static WebClientRefreshQueue forCounterpartRunnerAndOpenStateRequestable(
    final Consumer<ExtendedIterable<? extends ChainedNode>> counterpartRunner,
    final BooleanSupplier openStateRequester) {
    return new WebClientRefreshQueue(counterpartRunner, openStateRequester);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void updateControlOnCounterpart(
    final Control<?, ?> control,
    final boolean updateConstellationOrStyle) {
    final ExtendedIterable<Control<?, ?>> controls = ImmutableList.withElements(control);

    updateControlsOnCounterpart(controls, updateConstellationOrStyle);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void updateControlsOnCounterpart(
    final ExtendedIterable<Control<?, ?>> controls,
    final boolean updateConstellationOrStyle) {
    setUpdatingControlsOnCounterpartAsRequired(controls, updateConstellationOrStyle);

    if (!isUpdatingCounterpart()) {
      updateCounterpartAsLongAsRequired();
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void updateWebGuiOfCounterpart(
    final IWebGui<?> webGui,
    final boolean updateConstellationOrStyle) {
    setUpdatingWebGuiOfCounterpartAsRequired(webGui, updateConstellationOrStyle);

    if (!isUpdatingCounterpart()) {
      updateCounterpartAsLongAsRequired();
    }
  }

  /**
   * @throws RuntimeException if updating the counterpart is not required
   */
  private void assertUpdatingCounterpartIsRequired() {
    if (!updatingCounterpartIsRequired()) {
      throw GeneralException.withErrorMessage("Updating counterpart is not required.");
    }
  }

  /**
   * Sets the current {@link WebClientRefreshQueue} as updating the counterpart
   * and removes its next update ticket.
   * 
   * @return the next update ticket of the current {@link WebClientRefreshQueue}
   * @throws RuntimeException if updating the counterpart is not required
   */
  private synchronized UpdateTicket getNextUpdateTicket() {
    assertUpdatingCounterpartIsRequired();

    updatingCounterpart = true;

    final var localUpdateTicket = memberUpdateTicket;

    memberUpdateTicket = null;

    return localUpdateTicket;
  }

  /**
   * @param controls
   * @return the controls of the update ticket of the current
   *         {@link WebClientRefreshQueue} and the given controls
   */
  private LinkedList<Control<?, ?>> getStoredAllControlsFromUpdateTicketAndGivenControls(
    final ExtendedIterable<Control<?, ?>> controls) {
    final var allControls = LinkedList.fromIterable(memberUpdateTicket.getStoredControls());

    for (final var c : controls) {
      if (!allControls.contains(c)) {
        allControls.addAtEnd(c);
      }
    }

    return allControls;
  }

  /**
   * @return true if the current {@link WebClientRefreshQueue} is updating the
   *         counterpart, false otherwise
   */
  private synchronized boolean isUpdatingCounterpart() {
    return updatingCounterpart;
  }

  /**
   * Sets the current {@link WebClientRefreshQueue} as finished updating the
   * counterpart.
   */
  private synchronized void setFinishedUpdateCounterpart() {
    updatingCounterpart = false;
  }

  /**
   * Sets that updating the given controls on the counterpart is required.
   * 
   * @param controls
   * @param updateConstellationOrStyle
   */
  private synchronized void setUpdatingControlsOnCounterpartAsRequired(
    final ExtendedIterable<Control<?, ?>> controls,
    final boolean updateConstellationOrStyle) {
    if (updatingCounterpartIsRequired()) {
      if (memberUpdateTicket.isForSpecificControls()) {
        final var allControls = getStoredAllControlsFromUpdateTicketAndGivenControls(controls);

        memberUpdateTicket = UpdateTicket.forControls(allControls, updateConstellationOrStyle);
      }
    } else {
      memberUpdateTicket = UpdateTicket.forControls(controls, updateConstellationOrStyle);
    }
  }

  /**
   * Sets that updating the counterpart from the given webGui is required.
   * 
   * @param webGui
   * @param updateConstellationOrStyle
   */
  private synchronized void setUpdatingWebGuiOfCounterpartAsRequired(
    final IWebGui<?> webGui,
    final boolean updateConstellationOrStyle) {
    if (!updatingCounterpartIsRequired() || memberUpdateTicket.isForSpecificControls()) {
      memberUpdateTicket = UpdateTicket.forWebGui(webGui, updateConstellationOrStyle);
    }
  }

  /**
   * Updates the counterpart according to the next update ticket of the current
   * {@link WebClientRefreshQueue}.
   */
  private void updateCounterpart() {
    final var nextUpdateTicket = getNextUpdateTicket();

    updateCounterpart(nextUpdateTicket);

    setFinishedUpdateCounterpart();
  }

  /**
   * Updates the counterpart according to the given updateTicket.
   * 
   * @param updateTicket
   */
  private void updateCounterpart(final UpdateTicket updateTicket) {
    if (updateTicket.isForWholeWebGui()) {
      WebClientCounterpartUpdater
        .forCounterpartRunnerAndOpenStateRequestable(counterpartRunner, openStateRequestable)
        .updateCounterpartFromWebGui(updateTicket.getStoredWebGui());
    } else {
      WebClientPartialCounterpartUpdater
        .forCounterpartRunnerAndOpenStateRequestable(counterpartRunner, openStateRequestable)
        .updateControlsOnCounterpart(updateTicket.getStoredControls(), updateTicket.shouldUpdateConstellationOrStyle());
    }
  }

  /**
   * Updates the counterpart as long as updating the counterpart is required.
   */
  private void updateCounterpartAsLongAsRequired() {
    while (updatingCounterpartIsRequiredSynchronized()) {
      updateCounterpart();
    }
  }

  /**
   * @return true if updating the counterpart is required, false otherwise
   */
  private boolean updatingCounterpartIsRequired() {
    return memberUpdateTicket != null;
  }

  /**
   * @return true if updating the counterpart is required, false otherwise
   */
  private synchronized boolean updatingCounterpartIsRequiredSynchronized() {
    return updatingCounterpartIsRequired();
  }
}
