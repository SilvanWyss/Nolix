/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.foundation.nolixenvironment;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import ch.nolix.baseapi.environment.nolixenvironment.NolixDirectoryAndFileCatalog;

/**
 * @author Silvan Wyss
 */
public final class NolixEnvironmentService {
  /**
   * Prevents that an instance of the {@link NolixEnvironmentService} can be
   * created.
   */
  private NolixEnvironmentService() {
  }

  /**
   * @return the path of the Nolix configuration file
   */
  public static String getNolixConfigurationFilePath() {
    createFileIfDoesNotExist(NolixDirectoryAndFileCatalog.NOLIX_CONFIGURATION_FILE_PATH);

    return NolixDirectoryAndFileCatalog.NOLIX_CONFIGURATION_FILE_PATH;
  }

  /**
   * @return the path of the Nolix directory
   */
  public static String getNolixDirectoryPath() {
    createDirectoryIfDoesNotExist(NolixDirectoryAndFileCatalog.NOLIX_DIRECTORY_PATH);

    return NolixDirectoryAndFileCatalog.NOLIX_DIRECTORY_PATH;
  }

  /**
   * @return the path of the Nolix licenses directory
   */
  public static String getNolixLicensesDirectoryPath() {
    createDirectoryIfDoesNotExist(NolixDirectoryAndFileCatalog.NOLIX_LICENSES_DIRECTORY_PATH);

    return NolixDirectoryAndFileCatalog.NOLIX_LICENSES_DIRECTORY_PATH;
  }

  /**
   * @return the path of the Nolix log file
   */
  public static String getNolixLogFilePath() {
    createFileIfDoesNotExist(NolixDirectoryAndFileCatalog.NOLIX_LOG_FILE_PATH);

    return NolixDirectoryAndFileCatalog.NOLIX_LOG_FILE_PATH;
  }

  /**
   * Creates a directory with the given path if it does not exist.
   * 
   * @param path
   */
  private static void createDirectoryIfDoesNotExist(final String path) {
    final var localPath = Path.of(path);

    createDirectoryIfDoesNotExist(localPath);
  }

  /**
   * Creates a directory with the given path if it does not exist.
   * 
   * @param path
   */
  private static void createDirectoryIfDoesNotExist(final Path path) {
    if (!Files.exists(path)) {
      createDirectoryWhenDoesNotExist(path);
    }
  }

  /**
   * Creates a directory with the given path for the case that it does not
   * exist.
   * 
   * @param path
   * @throws RuntimeException if an error occurs
   */
  private static void createDirectoryWhenDoesNotExist(final Path path) {
    try {
      Files.createDirectory(path);
    } catch (final IOException ioException) {
      throw new UncheckedIOException(ioException);
    }
  }

  /**
   * Creates a file with the given filePath if it does not exist.
   * 
   * @param filePath
   */
  private static void createFileIfDoesNotExist(final String filePath) {
    final var localFilePath = Path.of(filePath);

    createFileIfDoesNotExist(localFilePath);
  }

  /**
   * Creates a file with the given filePath if it does not exist.
   * 
   * @param filePath
   */
  private static void createFileIfDoesNotExist(final Path filePath) {
    if (!Files.exists(filePath)) {
      createFileWhenDoesNotExist(filePath);
    }
  }

  /**
   * Creates a file with the given filePath for the case that it does not exist.
   * 
   * @param filePath
   * @throws RuntimeException if an error occurs
   */
  private static void createFileWhenDoesNotExist(final Path filePath) {
    try {
      final var directoryPath = filePath.getParent();
      createDirectoryIfDoesNotExist(directoryPath);
      Files.createFile(filePath);
    } catch (final IOException ioException) {
      throw new UncheckedIOException(ioException);
    }
  }
}
