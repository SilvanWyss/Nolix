/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.filesystem;

import java.io.File;

import ch.nolix.baseapi.commontype.stringtool.RegularExpressionPatternCatalog;
import ch.nolix.baseapi.environment.filesystem.IFileSystemItemAccessor;
import ch.nolix.baseapi.environment.filesystem.IFolderAccessor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * A file system item accessor can access a given file system item. A file
 * system item is a file or a folder.
 * 
 * @author Silvan Wyss
 */
public abstract class AbstractFileSystemItemAccessor implements IFileSystemItemAccessor {
  private final File internalAccessor;

  /**
   * Creates a new {@link AbstractFileSystemItemAccessor }for the file system item
   * with the given path.
   * 
   * @param path
   * @throws RuntimeException if there does not exist a file system item with the
   *                          given path in the file system on the local machine
   */
  protected AbstractFileSystemItemAccessor(final String path) {
    // Creates the internal file accessor of this file accessor.
    internalAccessor = new File(path);

    // Asserts that the given file path does not point to a directory.
    if (!internalAccessor.exists()) {
      throw InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        LowerCaseVariableNameCatalog.PATH,
        path,
        "is not a file system item");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getExtension() {
    final var array = RegularExpressionPatternCatalog.DOT_PATTERN.split(getName());

    return "." + array[array.length - 1];
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getName() {
    final var array = getPath().split("/");

    return array[array.length - 1];
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final IFolderAccessor getParentFolderAccessor() {
    return FolderAccessor.forFolderPath(internalAccessor.getParent());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getPath() {
    return internalAccessor.getAbsolutePath();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final long getSizeInBytes() {
    return getInternalAccessor().length();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean hasExtension(final String extension) {
    return getExtension().equals(extension);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isFile() {
    return getInternalAccessor().isFile();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isFolder() {
    return getInternalAccessor().isDirectory();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected final void finalize() throws Throwable {
    // Does nothing.
  }

  /**
   * @return the internal accessor of this file system item accessor
   */
  protected final File getInternalAccessor() {
    return internalAccessor;
  }
}
