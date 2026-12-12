/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.clientserver;

import ch.nolix.base.commontype.stringtool.StringTool;
import ch.nolix.base.environment.runningjar.RunningJar;
import ch.nolix.base.foundation.resource.ResourcePathCatalog;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.net.clientserver.ISslServerPage;

/**
 * @author Silvan Wyss
 */
public final class SslServerPage implements ISslServerPage {
  private static final String REQUIRE_JS_SCRIPT = RunningJar.getResource(ResourcePathCatalog.REQUIRE_JS);

  private static final String NOLIX_SCRIPT = RunningJar.getResource(ResourcePathCatalog.NOLIX_JS);

  private final String domain;

  private final int port;

  /**
   * Creates a new {@link SslServerPage} with the given domain and port.
   * 
   * @param domain
   * @param port
   */
  private SslServerPage(final String domain, final int port) {
    Validator.assertThat(domain).thatIsNamed(LowerCaseVariableNameCatalog.DOMAIN).isNotBlank();
    Validator.assertThat(port).thatIsNamed(LowerCaseVariableNameCatalog.PORT).isPort();

    this.domain = domain;
    this.port = port;
  }

  /**
   * @param domain
   * @param port
   * @return a new {@link SslServerPage} for the given domain and port
   */
  public static SslServerPage forDomainAndPort(final String domain, final int port) {
    return new SslServerPage(domain, port);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getDomain() {
    return domain;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getPort() {
    return port;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    return //
    "<!DOCTYPE html>\n"
    + "<html>\n"
    + "<head>\n"

    // The 'data:,' link avoids that a browser requests a favorite icon.
    + "<link id=\"icon\" rel=\"icon\" href=\"data:,\">\n"

    + "<script>\n"
    + REQUIRE_JS_SCRIPT
    + "</script>\n"
    + "<script>\n"
    + NOLIX_SCRIPT
    + "</script>\n"
    + getStartScript()
    + "<title\n>"
    + "Nolix\n"
    + "</title>\n"
    + "</head>\n"
    + "<body>\n"
    + "</body>\n"
    + "</html>\n";
  }

  /**
   * @return the domain of the server of the current {@link SslServerPage} in
   *         quotes
   */
  private String getServerDomainInQuotes() {
    return StringTool.getInSingleQuotes(getDomain());
  }

  /**
   * @return the start script of the current {@link SslServerPage}
   */
  private String getStartScript() {
    return //
    "<script>\n"
    + "require(['system/application/web-application/frontend-web-client'], function (FrontendWebClient_) {"
    + "var client = FrontendWebClient_.FrontendWebClient.toIpAndPortAndApplicationFromURLOnSecureWebSocket("
    + getServerDomainInQuotes()
    + ", "
    + getPort()
    + ");"
    + "});\n"
    + "</script>\n";
  }
}
