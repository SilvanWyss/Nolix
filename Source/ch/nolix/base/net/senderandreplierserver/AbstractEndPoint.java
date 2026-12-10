/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.senderandreplierserver;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.UnaryOperator;

import ch.nolix.base.net.baseendpoint.AbstractBaseEndPoint;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ClosedArgumentException;
import ch.nolix.baseapi.net.senderandreplierserver.EndPoint;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractEndPoint extends AbstractBaseEndPoint implements EndPoint {
  private static final long REPLIER_GETTING_DELAY_IN_MILLISECONDS = 5000;

  private final CompletableFuture<Void> replierSetting = new CompletableFuture<>();

  private final AtomicReference<Function<String, String>> memberReplier = new AtomicReference<>();

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean hasReplier() {
    return memberReplier.get() != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void setReplier(final UnaryOperator<String> replier) {
    // Asserts that the given replier is not null.
    Validator.assertThat(replier).thatIsNamed("replier").isNotNull();

    // Sets the replier of this end point.
    memberReplier.set(replier);

    // Wakes up all threads that wait to the replier.
    replierSetting.complete(null);
  }

  /**
   * @throws RuntimeException if the current {@link AbstractEndPoint} is closed
   */
  protected final void assertIsOpen() {
    if (isClosed()) {
      throw ClosedArgumentException.forArgument(this);
    }
  }

  /**
   * @return the replier of this end point
   * @throws ArgumentDoesNotHaveAttributeException if this end point does not have
   *                                               a replier
   */
  protected final Function<String, String> getStoredReplier() {
    try {
      // Blocks until the replier is set or the delay is over.
      replierSetting.get(REPLIER_GETTING_DELAY_IN_MILLISECONDS, TimeUnit.MILLISECONDS);
    } catch (final TimeoutException _) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "replier");
    } catch (final InterruptedException interruptedException) {
      Thread.currentThread().interrupt();
      throw WrapperException.forError(interruptedException);
    } catch (final ExecutionException executionException) {
      throw WrapperException.forError(executionException);
    }

    return memberReplier.get();
  }
}
