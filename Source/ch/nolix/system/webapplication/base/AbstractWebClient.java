/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webapplication.base;

import java.util.Optional;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;
import ch.nolix.base.net.clientserver.AbstractBackendClient;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.document.chainednode.ChainedNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotSupportMethodException;
import ch.nolix.baseapi.net.clientserver.Application;
import ch.nolix.baseapi.net.target.IApplicationTarget;
import ch.nolix.baseapi.web.cookie.ICookieManager;
import ch.nolix.system.webapplication.protocol.ClientCommandCreator;
import ch.nolix.systemapi.webapplication.basewebclientprotocol.CommandProtocol;

/**
 * @author Silvan Wyss
 * @param <C> the type of a {@link AbstractWebClient}.
 * @param <S> the type of the application service of the {@link Application} of
 *            a {@link AbstractWebClient}.
 */
public abstract class AbstractWebClient<C extends AbstractWebClient<C, S>, S>
extends AbstractBackendClient<C, S>
implements ICookieManager {
  private static final ClientCommandCreator BACKEND_WEB_CLIENT_COMMAND_CREATOR = new ClientCommandCreator();

  private final FileReader fileReader = FileReader.forBackendWebClient(this);

  /**
   * {@inheritDoc}
   */
  @Override
  public final void deleteCookieByName(final String name) {
    final var deleteCookieCommand = BACKEND_WEB_CLIENT_COMMAND_CREATOR.createDeleteCookieCommand(name);

    runOnCounterpart(deleteCookieCommand);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final Optional<String> getOptionalCookieValueByCookieName(final String cookieName) {
    final var cookieValueRequest = RequestCreator.createGetCookieValueRequestForCookieName(cookieName);
    final var cookieValueData = getDataFromCounterpart(cookieValueRequest);

    return cookieValueData.getOptionalHeader();
  }

  /**
   * @param urlParameterName
   * @return a {@link Optional} with the value of the URL parameter with the given
   *         urlParameterName if the counterpart of the current
   *         {@link AbstractWebClient} has such a URL parameter, an empty
   *         {@link Optional} otherwise
   */
  public final Optional<String> getOptionalUrlParameterValueByUrlParameterName(final String urlParameterName) {
    final var getUrlParameterValueRequest = //
    RequestCreator.createGetUrlParameterValueRequestForUrlParameterName(urlParameterName);

    final var urlParameterValueReply = getDataFromCounterpart(getUrlParameterValueRequest);

    return urlParameterValueReply.getOptionalHeader();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void setOrAddCookieWithNameAndValue(final String name, final String value) {
    final var addOrSetCookieCommand = BACKEND_WEB_CLIENT_COMMAND_CREATOR.createAddOrSetCookieCommand(name, value);

    runOnCounterpart(addOrSetCookieCommand);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected final void provideRun(final ChainedNode command) {
    switch (command.getHeader()) { // NOSONAR: A switch-statement allows to add probable additional cases.
      case CommandProtocol.RECEIVE_OPTIONAL_FILE:
        receiveOptionalFileFromCounterpart(command);
        break;
      default:
        runHereOnBaseBackendWebClient(command);
    }
  }

  /**
   * Runs the given command on the current {@link AbstractWebClient}.
   * 
   * @param command
   */
  protected abstract void runHereOnBaseBackendWebClient(ChainedNode command);

  /**
   * @return the files from the clipboard of the counterpart of the current
   *         {@link AbstractWebClient}
   * @throws RuntimeException because the current {@link AbstractWebClient} does
   *                          not support this method
   */
  final ExtendedIterable<byte[]> getFilesFromClipboardOfCounterpart() {
    throw ArgumentDoesNotSupportMethodException.forArgumentAndMethodName(this, "getFilesFromClipboard");
  }

  /**
   * @return the text from the clipboard of the counterpart of the current
   *         {@link AbstractWebClient}
   */
  final String getTextFromClipboardOfCounterpart() {
    final var getTextFromClipBoardCommand = RequestCreator.createGetTextFromClipboardRequest();

    return getDataFromCounterpart(getTextFromClipBoardCommand).getHeader();
  }

  /**
   * Opens a new tab with the given url on the counterpart of the current
   * {@link AbstractWebClient}.
   * 
   * @param url
   */
  final void openNewTabOnCounterpartWithUrl(final String url) {
    final var openNewTabCommand = BACKEND_WEB_CLIENT_COMMAND_CREATOR.createOpenNewTabCommand(url);

    runOnCounterpart(openNewTabCommand);
  }

  /**
   * @return the file the user selects on the counterpart of the current
   *         {@link AbstractWebClient} if the user selects one, an empty
   *         {@link Optional} otherwise
   */
  final Optional<byte[]> readOptionalFileFromCounterpart() {
    return fileReader.readOptionalFileFromCounterpart();
  }

  /**
   * Redirects the counterpart of the current {@link AbstractWebClient} to the
   * given applicationTarget.
   * 
   * @param applicationTarget
   */
  final void redirectCounterpartTo(final IApplicationTarget applicationTarget) {
    final var redirectCommand = BACKEND_WEB_CLIENT_COMMAND_CREATOR.createRedirectCommand(applicationTarget);

    runOnCounterpart(redirectCommand);
  }

  /**
   * Redirects the counterpart of the current {@link AbstractWebClient} to the
   * given url.
   * 
   * @param url
   */
  final void redirectCounterpartToUrl(final String url) {
    final var redirectToUrlCommand = BACKEND_WEB_CLIENT_COMMAND_CREATOR.createRedirectCommand(url);

    runOnCounterpart(redirectToUrlCommand);
  }

  /**
   * Runs the given command on the counterpart of the current
   * {@link AbstractWebClient}.
   * 
   * @param command
   */
  final void runOnCounterpart(final ImmutableChainedNode command) {
    super.runOnCounterpart(command);
  }

  /**
   * Saves the given bytes as file on the counterpart of the current
   * {@link AbstractWebClient}.
   * 
   * @param bytes
   */
  final void saveFileOnCounterpart(final byte[] bytes) {
    final var saveFileCommand = BACKEND_WEB_CLIENT_COMMAND_CREATOR.createSaveFileCommand(bytes);

    runOnCounterpart(saveFileCommand);
  }

  /**
   * Writes the given text to the clipboard of the counterpart of the current
   * {@link AbstractWebClient}.
   * 
   * @param text
   */
  final void writeTextToClipboardOfCounterpart(final String text) {
    final var writeTextToClipboardCommand = BACKEND_WEB_CLIENT_COMMAND_CREATOR.createWriteTextToClipBoardCommand(text);

    runOnCounterpart(writeTextToClipboardCommand);
  }

  /**
   * Receives the optional file of the given receiveOptionalFileCommand from the
   * counterpart of the current {@link AbstractWebClient}.
   * 
   * @param receiveOptionalFileCommand
   */
  private void receiveOptionalFileFromCounterpart(final ChainedNode receiveOptionalFileCommand) {
    fileReader.receiveOptionalFileFromCounterpart(receiveOptionalFileCommand);
  }
}
