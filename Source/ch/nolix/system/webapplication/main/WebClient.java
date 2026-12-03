/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webapplication.main;

import java.util.Base64;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.document.chainednode.ChainedNode;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.webapplication.base.AbstractWebClient;
import ch.nolix.system.webapplication.refreshqueue.WebClientRefreshQueue;
import ch.nolix.systemapi.control.uploader.IUploader;
import ch.nolix.systemapi.webapplication.component.IComponent;
import ch.nolix.systemapi.webapplication.webclientprotocol.CommandProtocol;
import ch.nolix.systemapi.webapplication.webclientprotocol.ControlCommandProtocol;
import ch.nolix.systemapi.webapplication.webclientprotocol.ObjectProtocol;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.main.IWebGui;

/**
 * @author Silvan Wyss
 * @param <S> the type of the application service of a {@link WebClient}
 */
public final class WebClient<S> extends AbstractWebClient<WebClient<S>, S> {
  private final WebClientRefreshQueue refreshQueue = //
  WebClientRefreshQueue.forCounterpartRunnerAndOpenStateRequestable(this::runOnCounterpart, this::isOpen);

  /**
   * {@inheritDoc}
   */
  @Override
  protected Node<?> provideData(final ChainedNode request) {
    throw InvalidArgumentException.forArgumentAndArgumentName(request, LowerCaseVariableNameCatalog.REQUEST);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void runHereOnBaseBackendWebClient(final ChainedNode command) {
    switch (command.getHeader()) { // NOSONAR: A switch-statement allows to add probable additional cases.
      case ObjectProtocol.GUI:
        runGuiCommand(command.getNextNode());
        break;
      default:
        throw InvalidArgumentException.forArgumentAndArgumentName(command, LowerCaseVariableNameCatalog.COMMAND);
    }
  }

  /**
   * Runs the given updateCommands on the counterpart of the current
   * {@link WebClient}.
   * 
   * @param updateCommands
   */
  void runOnCounterpart(final ExtendedIterable<? extends ChainedNode> updateCommands) {
    super.runOnCounterpart(updateCommands);
  }

  /**
   * Updates the given control on the counterpart of the current
   * {@link WebClient}.
   * 
   * @param control
   * @param updateConstellationOrStyle
   */
  void updateControlOnCounterpart(final Control<?, ?> control, final boolean updateConstellationOrStyle) {
    refreshQueue.updateControlOnCounterpart(control, updateConstellationOrStyle);
  }

  /**
   * Updates the given controls on the counterpart of the current
   * {@link WebClient}.
   * 
   * @param controls
   * @param updateConstellationOrStyle
   */
  void updateControlsOnCounterpart(
    final ExtendedIterable<Control<?, ?>> controls,
    final boolean updateConstellationOrStyle) {
    refreshQueue.updateControlsOnCounterpart(controls, updateConstellationOrStyle);
  }

  /**
   * Updates the counterpart of the current {@link WebClient} from the given
   * webGui.
   * 
   * @param webGui
   * @param updateConstellationOrStyle
   */
  void updateCounterpartFromWebGui(final IWebGui<?> webGui, final boolean updateConstellationOrStyle) {
    refreshQueue.updateWebGuiOfCounterpart(webGui, updateConstellationOrStyle);
  }

  /**
   * Refreshes the GUI of the counterpart of the current {@link WebClient}.
   */
  private void refreshCounterpartGui() {
    ((WebClientSession<S>) getStoredCurrentSession()).refresh();
  }

  /**
   * Runs the given command on the given control.
   * 
   * @param control
   * @param command
   */
  private void runCommandOnControl(final Control<?, ?> control, final ChainedNode command) {
    switch (command.getHeader()) { // NOSONAR: A switch-statement allows to add probable additional cases.
      case ControlCommandProtocol.RUN_HTML_EVENT:
        runHtmlEventCommand(control, command);
        break;
      case ControlCommandProtocol.SET_FILE:

        final var uploader = (IUploader) control;

        final var fileString = command.getSingleChildNodeHeader();

        // Important: The received fileString is a Base 64 encoded string.
        final var bytes = Base64.getDecoder().decode(fileString.substring(fileString.indexOf(',') + 1));

        uploader.setFile(bytes);

        break;
      default:
        throw InvalidArgumentException.forArgumentAndArgumentName(command, LowerCaseVariableNameCatalog.COMMAND);
    }
  }

  /**
   * Runs the given guiCommand on the control the given guiCommand addresses.
   * 
   * @param guiCommand
   */
  private void runControlCommand(final ChainedNode guiCommand) {
    final var command = guiCommand.getNextNode();
    final var internalControlId = guiCommand.getSingleChildNodeHeader();
    final var webClientSession = (WebClientSession<S>) getStoredCurrentSession();
    final var gui = webClientSession.getStoredGui();
    final var controls = gui.getStoredStructureControls();
    final var control = controls.getOptionalStoredFirst(c -> c.hasInternalId(internalControlId));

    // The Control could be removed on the server in the meanwhile.
    if (control.isPresent()) {
      runCommandOnControl(control.get(), command);
    }
  }

  /**
   * Runs the given guiCommand on the GUI of the current {@link WebClient}.
   * 
   * @param guiCommand
   */
  private void runGuiCommand(final ChainedNode guiCommand) {
    switch (guiCommand.getHeader()) {
      case ObjectProtocol.CONTROL_BY_INTERNAL_ID:
        runControlCommand(guiCommand);
        break;
      case CommandProtocol.SET_USER_INPUTS:
        runSetUserInputsCommand(guiCommand);
        break;
      default:
        throw InvalidArgumentException.forArgumentAndArgumentName(guiCommand, "GUI command");
    }
  }

  /**
   * Runs the HTML event of the given htmlEventCommand on the given
   * triggeredControl.
   * 
   * @param triggeredControl
   * @param htmlEventCommand
   */
  private void runHtmlEventCommand(final Control<?, ?> triggeredControl, final ChainedNode htmlEventCommand) {
    final var htmlEvent = htmlEventCommand.getSingleChildNodeHeader();

    WebClientHtmlEventExecutor.runHtmlEventOfTriggeredControlAndUpdateAccordingly(
      triggeredControl,
      htmlEvent,
      this::isOpen,
      this::refreshCounterpartGui,
      this::updateCounterpartWhenOpen);
  }

  /**
   * Sets the user inputs of the given guiCommand to the controls of the GUI of
   * the current {@link WebClient}.
   * 
   * @param guiCommand
   */
  private void runSetUserInputsCommand(final ChainedNode guiCommand) {
    final var webClientSession = (WebClientSession<S>) getStoredCurrentSession();
    final var gui = webClientSession.getStoredGui();
    final var controls = gui.getStoredControls();

    for (final var p : guiCommand.getChildNodes()) {
      final var internalControlId = p.getChildNodeAtOneBasedIndex(1).getHeader();
      final var userInput = p.getChildNodeAtOneBasedIndex(2).getHeaderOrEmptyString();
      final var control = controls.getOptionalStoredFirst(c -> c.hasInternalId(internalControlId));

      // The Control could be removed on the server in the meanwhile.
      if (control.isPresent()) {
        control.get().setUserInput(userInput);
      }
    }
  }

  /**
   * Updates the counterpart of the current {@link WebClient} according to the
   * refresh trigger of the given component for the case that the current
   * {@link WebClient} is open.
   * 
   * @param component
   */
  private void updateCounterpartWhenOpen(final IComponent component) {
    final var refreshBehavior = component.getRefreshTrigger();

    switch (refreshBehavior) {
      case DO_NOT_REFRESH:
        break;
      case REFRESH_GUI:
        refreshCounterpartGui();
        break;
      case REFRESH_COMPONENT:
        ((WebClientSession<S>) getStoredCurrentSession()).updateControlOnCounterpart(component, true);
        break;
      default:
        throw InvalidArgumentException.forArgument(refreshBehavior);
    }
  }

  /**
   * Updates the counterpart of the current {@link WebClient} for the given
   * control for the case that the current {@link WebClient} is open.
   * 
   * @param control
   */
  private void updateCounterpartWhenOpen(final Control<?, ?> control) {
    final var component = ControlHelper.getOptionalStoredParentComponentOfControl(control);

    if (component.isEmpty()) {
      refreshCounterpartGui();
    } else {
      updateCounterpartWhenOpen(component.get());
    }
  }
}
