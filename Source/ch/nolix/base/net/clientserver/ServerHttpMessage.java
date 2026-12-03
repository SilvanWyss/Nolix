/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.clientserver;

import ch.nolix.base.environment.runningjar.RunningJar;
import ch.nolix.base.foundation.resource.ResourcePathCatalog;
import ch.nolix.base.validation.validator.Validator;

record ServerHttpMessage(String serverIp, int serverPort) {
  private static final String REQUIRE_JS_SCRIPT = RunningJar.getResource(ResourcePathCatalog.REQUIRE_JS);

  private static final String NOLIX_SCRIPT = RunningJar.getResource(ResourcePathCatalog.NOLIX_JS);

  /**
   * Creates a new {@link ServerHttpMessage} with the given serverIp and
   * serverPort.
   * 
   * @param serverIp
   * @param serverPort
   */
  public ServerHttpMessage( // NOSONAR: This constructor does more than the default one.
    final String serverIp,
    final int serverPort) {
    Validator.assertThat(serverIp).thatIsNamed("server IP").isNotBlank();
    Validator.assertThat(serverPort).thatIsNamed("server port").isBetween(0, 65535);

    this.serverIp = serverIp;
    this.serverPort = serverPort;
  }

  /**
   * @return the server IP of the current {@link ServerHttpMessage}
   */
  public String getServerIp() {
    return serverIp;
  }

  /**
   * @return the server IP of the current {@link ServerHttpMessage} in single
   *         quotes
   */
  public String getServerIpInQuotes() {
    return "'" + getServerIp() + "'";
  }

  /**
   * @return the server port of the current {@link ServerHttpMessage}
   */
  public int getServerPort() {
    return serverPort;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    return //
    "HTTP/1.1 200 OK\r\n"
    + "Content-Type: text/html; charset=UTF-8\r\n"
    + "\r\n"
    + "<!DOCTYPE html>\n"
    + "<html>\n"
    + "<head>\n"

    // The 'data:,' link avoids that a browser requests a favorite icon.
    + "<link id=\"icon\" rel=\"icon\" href=\"data:,\">\n"

    + "<script>\n"
    + REQUIRE_JS_SCRIPT
    + "</script>\n"
    + "<script>\n"
    + NOLIX_SCRIPT +
    "</script>\n"
    + getMainScript()
    + "<title\n>"
    + "Nolix\n"
    + "</title>\n"
    + "</head>\n"
    + "<body>\n"
    + "</body>\n"
    + "</html>\r\n";
  }

  /**
   * @return the main script of the current {@link ServerHttpMessage}
   */
  private String getMainScript() {
    return //
    "<script>\n"
    + "require(['system/application/web-application/frontend-web-client'], function (FrontendWebClient_) {"
    + "var client = FrontendWebClient_.FrontendWebClient.toIpAndPortAndApplicationFromURL("
    + getServerIpInQuotes()
    + ", "
    + getServerPort()
    + ");"
    + "});\n"
    + "</script>\n";
  }
}
