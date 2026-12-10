/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.filesystem;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.environment.filesystem.IFileAccessor;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * A file accessor can access a given file.
 * 
 * @author Silvan Wyss
 */
public final class FileAccessor extends AbstractFileSystemItemAccessor implements IFileAccessor {
  /**
   * Creates a new {@link FileAccessor} for the file with the given filePath.
   * 
   * @param filePath
   * @throws RuntimeException if there does not exist a file with the given
   *                          filePath in the file system on the local machine
   */
  private FileAccessor(final String filePath) {
    if (!FileSystemAccessor.isFile(filePath)) {
      throw InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        LowerCaseVariableNameCatalog.FILE_PATH,
        filePath,
        "is not a file");
    }

    super(filePath);
  }

  /**
   * @param filePath
   * @return a new {@link FileAccessor} for the file with the given filePath
   * @throws RuntimeException if there does not exist a file with the given
   *                          filePath in the file system on the local machine
   */
  public static FileAccessor withFilePath(final String filePath) {
    return new FileAccessor(filePath);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clearFile() {
    overwriteFile(StringCatalog.EMPTY_STRING);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void overwriteFile(final byte[] bytes) {
    try (final var fileOutputStream = new FileOutputStream(getInternalAccessor())) {
      fileOutputStream.write(bytes);
      fileOutputStream.flush();
    } catch (final IOException exception) {
      throw WrapperException.forError(exception);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void overwriteFile(final String content) {
    try (final var printWriter = new PrintWriter(getInternalAccessor(), StandardCharsets.UTF_8)) {
      printWriter.print(content.replace("\n", "\r\n"));
      printWriter.flush();
    } catch (final IOException exception) {
      throw WrapperException.forError(exception);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String readFile() {
    return new String(readFileToBytes(), StandardCharsets.UTF_8).replace("\r", StringCatalog.EMPTY_STRING);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public byte[] readFileToBytes() {
    try {
      return Files.readAllBytes(getInternalAccessor().toPath());
    } catch (final IOException exception) {
      throw WrapperException.forError(exception);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ILinkedList<String> readFileToLines() {
    final ILinkedList<String> lines = LinkedList.createEmpty();

    try (
    final var bufferedReader = new BufferedReader(new FileReader(getInternalAccessor(), StandardCharsets.UTF_8))) {
      String line;
      while ((line = bufferedReader.readLine()) != null) {
        lines.addAtEnd(line);
      }
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }

    return lines;
  }
}
