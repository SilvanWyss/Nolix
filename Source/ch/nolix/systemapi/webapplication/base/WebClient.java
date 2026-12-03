/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.webapplication.base;

import java.util.Optional;

import ch.nolix.baseapi.net.clientserver.Application;
import ch.nolix.baseapi.net.clientserver.BackendClient;

/**
 * @author Silvan Wyss
 * @param <C> the type of a {@link WebClient}.
 * @param <S> the type of the application service of the {@link Application} of
 *            a {@link WebClient}.
 */
public interface WebClient<C extends WebClient<C, S>, S> extends BackendClient<C, S> {
  /**
   * @param urlParameterName
   * @return a {@link Optional} with the value of the URL parameter with the given
   *         urlParameterName if the counterpart of the current
   *         {@link WebClient} has such a URL parameter, an empty
   *         {@link Optional} otherwise
   */
  Optional<String> getOptionalUrlParameterValueByUrlParameterName(String urlParameterName);
}
