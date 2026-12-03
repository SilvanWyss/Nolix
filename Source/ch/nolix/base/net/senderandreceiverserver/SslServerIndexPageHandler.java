/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.senderandreceiverserver;

import ch.nolix.base.errorcontrol.logging.Logger;
import ch.nolix.base.validation.validator.Validator;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.util.CharsetUtil;

/**
 * @author Silvan Wyss
 */
public final class SslServerIndexPageHandler extends SimpleChannelInboundHandler<FullHttpRequest> {
  private final String htmlPage;

  /**
   * Creates a new {@link SslServerIndexPageHandler} with the given htmlPage.
   * 
   * @param htmlPage
   * @throws RuntimeException if the given htmlPage is null
   */
  private SslServerIndexPageHandler(String htmlPage) {
    Validator.assertThat(htmlPage).thatIsNamed("html page").isNotNull();

    this.htmlPage = htmlPage;
  }

  /**
   * @param htmlPage
   * @return a new {@link SslServerIndexPageHandler} with the given htmlPage
   * @throws RuntimeException if the given htmlPage is null
   */
  public static SslServerIndexPageHandler withHtmlPage(final String htmlPage) {
    return new SslServerIndexPageHandler(htmlPage);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) {
    Logger.logError(cause);
    ctx.close();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void channelRead0(final ChannelHandlerContext ctx, final FullHttpRequest req) throws Exception {
    // Handle a bad request.
    if (!req.decoderResult().isSuccess()) {
      sendHttpResponse(ctx, req,
        new DefaultFullHttpResponse(req.protocolVersion(), HttpResponseStatus.BAD_REQUEST, ctx.alloc().buffer(0)));
      return;
    }

    // Allow only GET methods.
    if (!HttpMethod.GET.equals(req.method())) {
      sendHttpResponse(ctx, req,
        new DefaultFullHttpResponse(req.protocolVersion(), HttpResponseStatus.FORBIDDEN, ctx.alloc().buffer(0)));
      return;
    }

    // Send the index page
    ByteBuf content = Unpooled.copiedBuffer(htmlPage, CharsetUtil.US_ASCII);
    FullHttpResponse res = new DefaultFullHttpResponse(req.protocolVersion(), HttpResponseStatus.OK, content);
    res.headers().set(HttpHeaderNames.CONTENT_TYPE, "text/html; charset=UTF-8");
    HttpUtil.setContentLength(res, content.readableBytes());
    sendHttpResponse(ctx, req, res);
  }

  /**
   * Sends the given HTTP response res for the given HTTP request req using the
   * given ctx.
   * 
   * @param ctx
   * @param req
   * @param res
   */
  private static void sendHttpResponse(
    final ChannelHandlerContext ctx,
    final FullHttpRequest req,
    final FullHttpResponse res) {
    // Generate an error page if response getStatus code is not OK (200).
    HttpResponseStatus responseStatus = res.status();
    if (responseStatus.code() != 200) {
      ByteBufUtil.writeUtf8(res.content(), responseStatus.toString());
      HttpUtil.setContentLength(res, res.content().readableBytes());
    }

    // Send the response and close the connection if necessary.
    boolean keepAlive = HttpUtil.isKeepAlive(req) && responseStatus.code() == 200;
    HttpUtil.setKeepAlive(res, keepAlive);
    ChannelFuture future = ctx.writeAndFlush(res);
    if (!keepAlive) {
      future.addListener(ChannelFutureListener.CLOSE);
    }
  }
}
