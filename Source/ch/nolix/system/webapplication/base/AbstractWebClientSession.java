/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webapplication.base;

import ch.nolix.base.net.clientserver.AbstractSession;
import ch.nolix.baseapi.net.clientserver.Application;
import ch.nolix.systemapi.gui.main.IFrontEndReader;
import ch.nolix.systemapi.gui.main.IFrontEndWriter;

/**
 * @author Silvan Wyss
 * @param <C> the type of the {@link AbstractWebClient} of a
 *            {@link AbstractWebClientSession}.
 * @param <S> the type of the application service of the {@link Application} of
 *            the {@link AbstractWebClient} of a
 *            {@link AbstractWebClientSession}.
 */
public abstract class AbstractWebClientSession<C extends AbstractWebClient<C, S>, S> extends AbstractSession<C, S> {
  /**
   * @return a new frontend reader for the parent client of the current
   *         {@link AbstractWebClientSession}
   */
  protected final IFrontEndReader createFrontendReader() {
    return FrontendReader.forBackendWebClient(getStoredParentClient());
  }

  /**
   * @return a new frontend writer for the parent client of the current
   *         {@link AbstractWebClientSession}
   */
  protected final IFrontEndWriter createFrontendWriter() {
    return FrontendWriter.forBackendWebClient(getStoredParentClient());
  }
}
