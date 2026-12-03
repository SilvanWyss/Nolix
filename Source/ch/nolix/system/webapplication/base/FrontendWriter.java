/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webapplication.base;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.net.target.IApplicationTarget;
import ch.nolix.systemapi.gui.main.IFrontEndWriter;

final class FrontendWriter implements IFrontEndWriter {
  private final AbstractWebClient<?, ?> parentBackendWebClient;

  /**
   * Creates a new {@link FrontendWriter} with the given parentBackendWebClient.
   * 
   * @param parentBackendWebClient
   */
  private FrontendWriter(final AbstractWebClient<?, ?> parentBackendWebClient) {
    Validator.assertThat(parentBackendWebClient).thatIsNamed("parent backend web client").isNotNull();

    this.parentBackendWebClient = parentBackendWebClient;
  }

  /**
   * @param backendWebClient
   * @return a new {@link FrontendWriter} for the given backendWebClient
   */
  public static FrontendWriter forBackendWebClient(
    final AbstractWebClient<?, ?> backendWebClient) {
    return new FrontendWriter(backendWebClient);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void openNewTabWithUrl(final String url) {
    parentBackendWebClient.openNewTabOnCounterpartWithUrl(url);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void redirectTo(final IApplicationTarget applicationTarget) {
    parentBackendWebClient.redirectCounterpartTo(applicationTarget);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void redirectToUrl(final String url) {
    parentBackendWebClient.redirectCounterpartToUrl(url);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void saveFile(final byte[] bytes) {
    parentBackendWebClient.saveFileOnCounterpart(bytes);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void writeTextToClipboard(final String text) {
    parentBackendWebClient.writeTextToClipboardOfCounterpart(text);
  }
}
