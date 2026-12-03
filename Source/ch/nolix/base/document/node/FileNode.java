/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.document.node;

import java.util.function.Predicate;

import ch.nolix.base.datastructure.extendediterableview.ExtendedIterableView;
import ch.nolix.base.environment.filesystem.FileAccessor;
import ch.nolix.base.environment.filesystem.FileSystemAccessor;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.document.node.IMutableNode;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.environment.filesystem.IFileAccessor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * A {@link FileNode} is a specification that is stored in a file.
 * 
 * @author Silvan Wyss
 */
public final class FileNode extends AbstractMutableNode<FileNode> {
  private final IMutableNode<?> internalSpecification;

  private final IFileAccessor fileAccessor;

  private final FileNode parentFileNode;

  /**
   * Creates a new {@link FileNode} with the given file path. Creates a new file
   * if there does not exist a file with the given file path. Access and changes
   * the file if there exists a file with the given file path.
   * 
   * @param filePath
   */
  private FileNode(final String filePath) {
    // Handles the case that there does not exist a file system item with the given
    // filePath.
    if (!FileSystemAccessor.exists(filePath)) {
      fileAccessor = FileSystemAccessor.createFile(filePath);

      // Handles the case that there exists a file with the given filePath.
    } else if (FileSystemAccessor.isFile(filePath)) {
      fileAccessor = FileAccessor.withFilePath(filePath);

      // Handles the case that there exists file system item with the given filePath
      // that is not a file.
    } else {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(filePath, "is not a file");
    }

    internalSpecification = MutableNode.fromFile(filePath);

    parentFileNode = null;
  }

  /**
   * Creates a new {@link FileNode} that: -Belongs to the given parentFileNode.
   * -Has the given internal specification.
   * 
   * @param parentFileNode
   * @param internalSpecification
   */
  private FileNode(final FileNode parentFileNode, final IMutableNode<?> internalSpecification) {
    // Asserts that the given simple persistent specification is not null.
    Validator
      .assertThat(parentFileNode)
      .isOfType(FileNode.class);

    // Asserts that the given internal specification is not null.
    Validator.assertThat(internalSpecification)
      .thatIsNamed("internal specification")
      .isNotNull();

    // Sets the simple persistent specification of the current SubNode.
    this.parentFileNode = parentFileNode;

    // Sets the internal specification of the current SubNode.
    this.internalSpecification = internalSpecification;

    fileAccessor = null;
  }

  /**
   * @param filePath
   * @return a new {@link FileNode} for the file with the given filePath
   */
  public static FileNode withFilePath(final String filePath) {
    return new FileNode(filePath);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FileNode addChildNode(final Node<?> childNode) {
    internalSpecification.addChildNode(childNode);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FileNode addChildNodes(final Node<?>... childNodes) {
    internalSpecification.addChildNodes(childNodes);
    save();

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <N extends Node<?>> FileNode addChildNodes(final Iterable<N> childNodes) {
    internalSpecification.addChildNodes(childNodes);
    save();

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FileNode addChildNodesFromStrings(final Iterable<String> strings) {
    internalSpecification.addChildNodesFromStrings(strings);
    save();

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FileNode addChildNodesFromStrings(final String... strings) {
    internalSpecification.addChildNodesFromStrings(strings);
    save();

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getHeader() {
    return internalSpecification.getHeader();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterableView<FileNode> getStoredChildNodes() {
    return //
    ExtendedIterableView.forIterable(
      internalSpecification.getStoredChildNodes().to(
        a -> new FileNode(getStoredRootFileNode(), a)));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasHeader() {
    return internalSpecification.hasHeader();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FileNode removeAndGetStoredFirstChildNodeThat(final Predicate<Node<?>> selector) {
    final var attribute = internalSpecification.removeAndGetStoredFirstChildNodeThat(selector::test);
    save();

    return new FileNode(this, attribute);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeChildNodes() {
    internalSpecification.removeChildNodes();
    save();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeFirstChildNodeThat(final Predicate<Node<?>> selector) {
    internalSpecification.removeFirstChildNodeThat(selector);
    save();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeFirstChildNodeWithHeader(final String header) {
    internalSpecification.removeFirstChildNodeWithHeader(header);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeHeader() {
    internalSpecification.removeHeader();

    save();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void replaceFirstChildNodeWithGivenHeaderByGivenNode(final String header, final Node<?> node) {
    internalSpecification.replaceFirstChildNodeWithGivenHeaderByGivenNode(header, node);
    save();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void reset() {
    removeHeader();
    removeChildNodes();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public FileNode setHeader(final String header) {
    internalSpecification.setHeader(header);
    save();

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Node<?> withNewHeader(final String header) {
    return ImmutableNode.withHeaderAndChildNodes(header, getStoredChildNodes());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected FileNode asConcrete() {
    return this;
  }

  /**
   * @return the root {@link FileNode} of the current {@link FileNode}
   */
  private FileNode getStoredRootFileNode() {
    if (!isRootFileNode()) {
      return parentFileNode.getStoredRootFileNode();
    }

    return this;
  }

  /**
   * @return true if the current {@link FileNode} is a root {@link FileNode},
   *         false otherwise
   */
  private boolean isRootFileNode() {
    return fileAccessor != null;
  }

  /**
   * Saves this {@link FileNode}.
   * 
   * @throws RuntimeException if an error occurs
   */
  private void save() {
    if (!isRootFileNode()) {
      save();
    } else {
      fileAccessor.overwriteFile(internalSpecification.toFormattedString());
    }
  }
}
