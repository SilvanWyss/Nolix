/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.template.webgui.dialog;

import ch.nolix.base.foundation.util.FunctionService;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.baseapi.programcontrol.builder.Builder;
import ch.nolix.system.control.label.Label;
import ch.nolix.system.control.verticalstack.VerticalStack;
import ch.nolix.system.webgui.main.Layer;
import ch.nolix.systemapi.control.container.ContainerRole;
import ch.nolix.systemapi.control.label.LabelRole;
import ch.nolix.systemapi.webgui.main.ILayer;
import ch.nolix.systemapi.webgui.main.LayerRole;

/**
 * @author Silvan Wyss
 */
public final class WaitDialogBuilder implements Builder<ILayer> {
  private static final Runnable DEFAULT_JOB = FunctionService::doNothing;

  private static final Runnable DEFAULT_TERMINAL_ACTION = FunctionService::doNothing;

  private Runnable job = DEFAULT_JOB;

  private Runnable terminalAction = DEFAULT_TERMINAL_ACTION;

  /**
   * {@inheritDoc}
   */
  @Override
  public ILayer build() {
    final var waitDialog = new Layer()
      .setRole(LayerRole.DIALOG_LAYER)
      .setRootControl(
        new VerticalStack()
          .setRole(ContainerRole.DIALOG_CONTAINER)
          .addControl(
            new Label()
              .setRole(LabelRole.MAIN_LABEL)
              .setText("Please wait...")));

    FlowController.runInBackgroundAndOrder(getJob(), waitDialog::removeSelfFromGui, getTerminalAction());

    return waitDialog;
  }

  /**
   * Sets the given job to the current {@link WaitDialogBuilder}.
   * 
   * @param job
   * @return the current {@link WaitDialogBuilder}
   */
  public WaitDialogBuilder setJob(final Runnable job) {
    this.job = job;

    return this;
  }

  /**
   * Sets the given terminalAction to the current {@link WaitDialogBuilder}.
   * 
   * @param terminalAction
   * @return the current {@link WaitDialogBuilder}
   */
  public WaitDialogBuilder setTerminalAction(final Runnable terminalAction) {
    this.terminalAction = terminalAction;

    return this;
  }

  /**
   * @return the job of the current {@link WaitDialogBuilder}
   */
  private Runnable getJob() {
    return job;
  }

  /**
   * @return the terminal action of the current {@link WaitDialogBuilder}
   */
  private Runnable getTerminalAction() {
    return terminalAction;
  }
}
