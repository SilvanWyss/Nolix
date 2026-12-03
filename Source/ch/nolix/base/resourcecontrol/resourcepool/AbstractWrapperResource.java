/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.resourcecontrol.resourcepool;

import ch.nolix.base.resourcecontrol.closecontroller.CloseController;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentBelongsToParentException;
import ch.nolix.baseapi.resourcecontrol.closecontroller.GroupCloseable;
import ch.nolix.baseapi.resourcecontrol.closecontroller.ICloseController;
import ch.nolix.baseapi.resourcecontrol.resourcerequest.OpennessRequestable;

/**
 * @author Silvan Wyss
 * @param <W> the type of a {@link AbstractWrapperResource}.
 * @param <R> the type of the resource of a {@link AbstractWrapperResource}.
 */
public abstract class AbstractWrapperResource<W extends AbstractWrapperResource<W, R>, R extends GroupCloseable>
implements GroupCloseable {
  private AbstractResourcePool<W, R> memberParentResourcePool;

  private final R resource;

  private final ICloseController closeController = CloseController.forElement(this);

  /**
   * Creates a new {@link AbstractWrapperResource} with the given resource.
   * 
   * @param resource
   */
  protected AbstractWrapperResource(final R resource) {
    Validator.assertThat(resource).fulfills(OpennessRequestable::isOpen);

    this.resource = resource;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ICloseController getStoredCloseController() {
    return closeController;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void noteClose() {
    memberParentResourcePool.takeBackResource(resource);
  }

  /**
   * @return the resource of the current {@link AbstractWrapperResource}
   */
  protected final R getStoredResource() {
    return resource;
  }

  /**
   * Sets the given parentResourcePool to the current
   * {@link AbstractWrapperResource}.
   * 
   * @param parentResourcePool
   * @throws RuntimeException if the given parentResourcePool is not open
   * @throws RuntimeException if the current {@link AbstractWrapperResource}
   *                          belongs already to a resource pool
   */
  final void setParentResourcePool(final AbstractResourcePool<W, R> parentResourcePool) {
    Validator
      .assertThat(parentResourcePool)
      .thatIsNamed("parent resource pool")
      .fulfills(OpennessRequestable::isOpen);

    assertDoesNotBelongToResourcePool();

    memberParentResourcePool = parentResourcePool;
  }

  /**
   * @throws RuntimeException if the current {@link AbstractWrapperResource}
   *                          belongs to a resource pool
   */
  private void assertDoesNotBelongToResourcePool() {
    if (belongsToResourcePool()) {
      throw ArgumentBelongsToParentException.forArgumentAndParent(this, memberParentResourcePool);
    }
  }

  /**
   * @return true if the current {@link AbstractWrapperResource} belongs to a
   *         resource pool, false otherwise
   */
  private boolean belongsToResourcePool() {
    return memberParentResourcePool != null;
  }
}
