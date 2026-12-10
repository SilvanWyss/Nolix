/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.senderandreceiverserver;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;

import ch.nolix.base.environment.filesystem.FileSystemAccessor;
import ch.nolix.base.net.ssl.SslCertificateKeyReader;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.net.ssl.ISslCertificate;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;

final class SslServerSslContextCreator {
  private static final String PASSWORD = "my_password";

  private static final char[] PASSWORD_AS_CHAR_ARRAY = PASSWORD.toCharArray();

  private static final SslCertificateKeyReader SSL_CERTIFICATE_KEY_READER = new SslCertificateKeyReader();

  /**
   * Prevents that an instance of the {@link SslServerSslContextCreator} can be
   * created.
   */
  private SslServerSslContextCreator() {
  }

  /**
   * @param sslCertificate
   * @return a new {@link SslContext} for the given sslCertificate
   */
  public static SslContext createSslContext(final ISslCertificate sslCertificate) {
    try {
      final var cert = getCert(sslCertificate);
      final var key = getPrivateKey(sslCertificate);
      final var keystore = KeyStore.getInstance("JKS");

      keystore.load(null, PASSWORD_AS_CHAR_ARRAY);
      keystore.setCertificateEntry("cert-alias", cert);
      keystore.setKeyEntry("key-alias", key, PASSWORD_AS_CHAR_ARRAY, new Certificate[] { cert });

      final var keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());

      keyManagerFactory.init(keystore, PASSWORD_AS_CHAR_ARRAY);

      final var sslContext = SSLContext.getInstance("TLS");

      sslContext.init(keyManagerFactory.getKeyManagers(), null, null);

      final var sslContextBuilder = SslContextBuilder.forServer(keyManagerFactory);

      return sslContextBuilder.build();
    } catch (final CertificateException
    | InvalidKeySpecException
    | IOException
    | KeyManagementException
    | KeyStoreException
    | NoSuchAlgorithmException
    | UnrecoverableEntryException exception) {
      throw WrapperException.forError(exception);
    }
  }

  /**
   * @param sslCertificate
   * @return the X.509 certificate of the public key PEM file of the given
   *         sslCertificate
   * @throws CertificateException if the certificate cannot be generated
   */
  private static X509Certificate getCert(final ISslCertificate sslCertificate) throws CertificateException {
    final var filePath = sslCertificate.getPublicKeyPemFilePath();

    return //
    (X509Certificate) CertificateFactory
      .getInstance("X509")
      .generateCertificate(new ByteArrayInputStream(FileSystemAccessor.readFileToBytes(filePath)));
  }

  /**
   * @param sslCertificate
   * @return the private key of the private key PEM file of the given
   *         sslCertificate
   * @throws InvalidKeySpecException  if the private key is not valid
   * @throws NoSuchAlgorithmException if the key algorithm is not available
   */
  private static PrivateKey getPrivateKey(final ISslCertificate sslCertificate)
  throws InvalidKeySpecException, NoSuchAlgorithmException {
    final var privateKeyPemFilePath = sslCertificate.getPrivateKeyPemFilePath();
    final var privateKey = SSL_CERTIFICATE_KEY_READER.readKeyFromPemFile(privateKeyPemFilePath);
    final var privateKeyAsBytes = Base64.getDecoder().decode(privateKey);
    final var keySpec = new PKCS8EncodedKeySpec(privateKeyAsBytes);
    final var keyFactory = KeyFactory.getInstance("EC");

    return keyFactory.generatePrivate(keySpec);
  }
}
