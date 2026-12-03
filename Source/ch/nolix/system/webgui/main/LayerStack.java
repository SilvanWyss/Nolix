/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import java.util.Optional;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.main.ILayer;
import ch.nolix.systemapi.webgui.main.ILayerStack;
import ch.nolix.systemapi.webgui.main.IWebGui;

/**
 * @author Silvan Wyss
 */
public final class LayerStack implements ILayerStack {
  private final IWebGui<?> parentGui;

  private Runnable removeLayerAction;

  // multi-atribute
  private final ILinkedList<Layer> layers = LinkedList.createEmpty();

  /**
   * Creates a new {@link LayerStack} with the given parentGui.
   * 
   * @param parentGui
   */
  private LayerStack(final IWebGui<?> parentGui) {
    Validator.assertThat(parentGui).thatIsNamed("parent gui").isNotNull();

    this.parentGui = parentGui;
  }

  /**
   * @param webGui
   * @return a new {@link LayerStack} for the given webGui
   */
  public static LayerStack forWebGui(final IWebGui<?> webGui) {
    return new LayerStack(webGui);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clear() {
    while (containsAny()) {
      removeLayer(getStoredTopLayer());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsControl(final Control<?, ?> control) {
    return getStoredLayers().containsMatching(l -> l.containsControl(control));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getLayerCount() {
    return getStoredLayers().getCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Optional<Control<?, ?>> getOptionalStoredControlByInternalId(final String internalId) {
    for (final var l : getStoredLayers()) {
      final var control = l.getOptionalStoredControlByInternalId(internalId);

      if (control.isPresent()) {
        return control;
      }
    }

    return Optional.empty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<Control<?, ?>> getStoredControls() {
    return getStoredLayers().toMultiples(ILayer::getStoredControls);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<? extends ILayer> getStoredLayers() {
    return layers;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<Control<?, ?>> getStoredStructureControls() {
    return getStoredLayers().toMultiples(ILayer::getStoredStructureControls);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ILayer getStoredTopLayer() {
    return getStoredLayers().getStoredLast();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasRemoveLayerAction() {
    return removeLayerAction != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return getStoredLayers().isEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ILayerStack pushLayer(final ILayer layer) {
    final var localLayer = (Layer) layer;

    localLayer.setParentGui(parentGui);
    layers.addAtEnd(localLayer);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ILayerStack pushLayerWithRootControl(final Control<?, ?> rootControl) {
    return pushLayer(new Layer().setRootControl(rootControl));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeLayer(final ILayer layer) {
    layers.removeStrictlyFirstOccurrenceOf(layer);

    runProbableRemoveLayerAction();
  }

  // mehod
  /**
   * {@inheritDoc}
   */
  @Override
  public ILayerStack setRemoveLayerAction(final Runnable removeLayerAction) {
    Validator.assertThat(removeLayerAction).thatIsNamed("remove layer action").isNotNull();

    this.removeLayerAction = removeLayerAction;

    return this;
  }

  /**
   * Runs the remove layer action of the current {@link LayerStack} if it has
   * one.
   */
  private void runProbableRemoveLayerAction() {
    if (hasRemoveLayerAction()) {
      removeLayerAction.run();
    }
  }
}
