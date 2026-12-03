/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.graphic.image;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;

import ch.nolix.base.datastructure.extendediterableview.ExtendedIterableView;
import ch.nolix.base.datastructure.matrix.MutableMatrix;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.environment.runningjar.RunningJar;
import ch.nolix.base.errorcontrol.generalexception.WrapperException;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.matrix.IMatrix;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PluralPascalCaseVariableNameCatalog;
import ch.nolix.system.element.mutableelement.AbstractMutableElementWithProperties;
import ch.nolix.system.element.proxyproperty.ValueProxyProperty;
import ch.nolix.system.graphic.color.Color;
import ch.nolix.system.graphic.color.X11ColorCatalog;
import ch.nolix.systemapi.graphic.color.IColor;
import ch.nolix.systemapi.graphic.image.IMutableImage;
import ch.nolix.systemapi.graphic.image.Image;

/**
 * @author Silvan Wyss
 */
public final class MutableImage // NOSONAR: A MutableImage is a principal object thus it has many methods.
extends AbstractMutableElementWithProperties implements IMutableImage<MutableImage> {
  private static final String PIXEL_ARRAY_HEADER = "PixelArray";

  private static final String JPG_STRING = "JPGString";

  private final MutableMatrix<IColor> pixels;

  @SuppressWarnings("unused")
  private final ValueProxyProperty pixelsExtractor = //
  ValueProxyProperty.withNameAndValueSpecificationConsumerAndValueSpecificationSupplier(
    PIXEL_ARRAY_HEADER,
    this::setPixelArray,
    this::getPixelArraySpecification);

  private String optionalBase64PngString;

  private String optionalBase64JpgString;

  private ImmutableNode optionalPixelArraySpecification;

  private BufferedImage optionalBufferedImage;

  /**
   * Creates a new {@link MutableImage} with the given pixels.
   * 
   * @param pixels
   */
  private MutableImage(final MutableMatrix<IColor> pixels) {
    this.pixels = pixels;
  }

  /**
   * @param image
   * @return a new {@link MutableImage} with the pixels of the given image
   */
  public static MutableImage fromAnyImage(final Image image) {
    return withPixels(image.getPixels());
  }

  /**
   * @param bytes
   * @return a new {@link MutableImage} from the given bytes
   */
  public static MutableImage fromBytes(final byte[] bytes) {
    final var bufferedImage = BufferedImageCreator.createBufferedImageFromBytes(bytes);

    return fromBufferedImage(bufferedImage);
  }

  /**
   * @param bufferedImage
   * @return a new {@link MutableImage} from the given bufferedImage
   */
  public static MutableImage fromBufferedImage(final BufferedImage bufferedImage) {
    final var image = MutableImage.withWidthAndHeightAndWhiteColor(bufferedImage.getWidth(), bufferedImage.getHeight());
    for (var i = 1; i <= image.getWidth(); i++) {
      for (var j = 1; j <= image.getHeight(); j++) {
        final var pixel = bufferedImage.getRGB(i - 1, j - 1);
        image.setPixel(
          i,
          j,
          Color.withRedValueAndGreenValueAndBlueValueAndAlphaValue(
            (pixel >> 16) & 0xff,
            (pixel >> 8) & 0xff,
            pixel & 0xFF,
            (pixel >> 24) & 0xff));
      }
    }

    return image;
  }

  /**
   * @param filePath
   * @return a new {@link MutableImage} from the file with the given filePath
   */
  public static MutableImage fromFile(final String filePath) {
    final var bufferedImage = BufferedImageCreator.createBufferedImageFromFileWithFilePath(filePath);

    return fromBufferedImage(bufferedImage);
  }

  /**
   * @param path
   * @return a new {@link MutableImage} from the resource with the given path
   */
  public static MutableImage fromResource(final String path) {
    return fromBytes(RunningJar.getResourceAsBytes(path));
  }

  /**
   * @param specification
   * @return a new {@link MutableImage} from the given specification
   * @throws RuntimeException if the given specification does not represent an
   *                          image
   */
  public static MutableImage fromSpecification(final Node<?> specification) {
    if (specification.containsChildNodeWithHeader(JPG_STRING)) {
      final var jpgString = specification.getStoredFirstChildNodeWithHeader(JPG_STRING).getSingleChildNodeHeader();

      return fromBytes(Base64.getDecoder().decode(jpgString.substring(jpgString.indexOf(',') + 1)));
    }

    final var pixelArraySpecification = specification.getStoredFirstChildNodeWithHeader(PIXEL_ARRAY_HEADER);

    final var width = //
    pixelArraySpecification
      .getStoredFirstChildNodeWithHeader(PascalCaseVariableNameCatalog.WIDTH)
      .getSingleChildNodeAsInt();

    final var height = //
    pixelArraySpecification
      .getStoredFirstChildNodeWithHeader(PascalCaseVariableNameCatalog.HEIGHT)
      .getSingleChildNodeAsInt();

    final var pixelArray = //
    pixelArraySpecification.getStoredFirstChildNode(a -> a.hasHeader(PluralPascalCaseVariableNameCatalog.PIXELS));

    final var image = MutableImage.withWidthAndHeightAndWhiteColor(width, height);

    image.setPixelArray(pixelArray);

    return image;
  }

  /**
   * @param string
   * @return a new {@link MutableImage} from the given string
   */
  public static MutableImage fromString(final String string) {
    return fromSpecification(ImmutableNode.fromString(string));
  }

  /**
   * @param pixels
   * @return a new {@link MutableImage} with the given pixels
   */
  public static MutableImage withPixels(final IMatrix<IColor> pixels) {
    return new MutableImage(MutableMatrix.fromMatrix(pixels));
  }

  /**
   * @param width
   * @param height
   * @param color
   * @return a new {@link MutableImage} with the given width and height whose
   *         pixels have the given color
   */
  public static MutableImage withWidthAndHeightAndColor(final int width, final int height, final IColor color) {
    Validator.assertThat(width).thatIsNamed(LowerCaseVariableNameCatalog.WIDTH).isPositive();
    Validator.assertThat(height).thatIsNamed(LowerCaseVariableNameCatalog.HEIGHT).isPositive();
    Validator.assertThat(color).thatIsNamed(Color.class).isNotNull();

    MutableMatrix<IColor> pixels = MutableMatrix.createEmpty();

    if (width > 0 && height > 0) {
      final var row = new Color[width];
      for (var i = 0; i < width; i++) {
        row[i] = Color.fromColor(color);
      }

      for (var i = 1; i <= height; i++) {
        pixels.addRow(ExtendedIterableView.forArray(row));
      }
    }

    return new MutableImage(pixels);
  }

  /**
   * @param width
   * @param height
   * @return a new {@link MutableImage} with the given width and height whose
   *         pixels are white
   */
  public static MutableImage withWidthAndHeightAndWhiteColor(final int width, final int height) {
    return withWidthAndHeightAndColor(width, height, X11ColorCatalog.WHITE);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IColor getBottomLeftPixel() {
    return getPixel(1, getHeight());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IColor getBottomRightPixel() {
    return getPixel(getWidth(), getHeight());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage getCopy() {
    return new MutableImage(pixels.getCopy());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getHeight() {
    return pixels.getRowCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IColor getPixel(final int xPosition, final int yPosition) {
    return pixels.getStoredAtOneBasedRowIndexAndColumnIndex(yPosition, xPosition);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getPixelCount() {
    return pixels.getCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableMatrix<IColor> getPixels() {
    return pixels.getCopy();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage getSection(final int xPosition, final int yPosition, final int width, final int height) {
    Validator.assertThat(xPosition).thatIsNamed("x-position").isPositive();
    Validator.assertThat(xPosition).thatIsNamed("y-position").isPositive();

    Validator
      .assertThat(width)
      .thatIsNamed(LowerCaseVariableNameCatalog.WIDTH)
      .isBetween(0, getWidth() - xPosition + 1);

    Validator
      .assertThat(height)
      .thatIsNamed(LowerCaseVariableNameCatalog.WIDTH)
      .isBetween(0, getHeight() - yPosition + 1);

    final var section = MutableImage.withWidthAndHeightAndWhiteColor(width, height);
    for (var i = 1; i <= width; i++) {
      for (var j = 1; j <= height; j++) {
        section.setPixel(i, j, getPixel(xPosition + i - 1, yPosition + j - 1));
      }
    }

    return section;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IColor getTopLeftPixel() {
    return getPixel(1, 1);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IColor getTopRightPixel() {
    return getPixel(getWidth(), 1);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getWidth() {
    return pixels.getColumnCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void reset() {
    removeGeneratedOutputs();

    final var pixelCount = getPixelCount();
    for (var i = 1; i <= pixelCount; i++) {
      pixels.setAt(i, X11ColorCatalog.WHITE);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage setPixel(final int xPosition, final int yPosition, final IColor color) {
    removeGeneratedOutputs();

    pixels.setAtOneBasedRowIndexAndColumnIndex(yPosition, xPosition, color);

    return this;
  }

  /**
   * Sets the pixels the given pixelArray specifies to the current
   * {@link MutableImage}.
   * 
   * @param pixelArray
   */
  public void setPixelArray(final Node<?> pixelArray) {
    final var pixelSpecifications = pixelArray.getStoredChildNodes();

    Validator.assertThat(pixelSpecifications.getCount()).thatIsNamed("number of pixels").isEqualTo(getPixelCount());

    removeGeneratedOutputs();

    var index = 1;

    for (final var p : pixelSpecifications) {
      final var pixel = Color.fromString(p.getHeader());

      pixels.setAt(index, pixel);
      index++;
    }
  }

  /**
   * Sets the given pixelArray as pixels to the current {@link MutableImage}.
   * 
   * @param pixelArray
   */
  public void setPixelArray(final ExtendedIterable<IColor> pixelArray) {
    Validator.assertThat(pixelArray.getCount()).thatIsNamed("number of pixels").isEqualTo(getPixelCount());

    removeGeneratedOutputs();

    var index = 1;

    for (final var p : pixelArray) {
      pixels.setAt(index, p);
      index++;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toBase64Jpg() {
    if (optionalBase64JpgString == null) {
      optionalBase64JpgString = generateBase64JpgString();
    }

    return optionalBase64JpgString;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toBase64Png() {
    if (optionalBase64PngString == null) {
      optionalBase64PngString = generateBase64PngString();
    }

    return optionalBase64PngString;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public BufferedImage toBufferedImage() {
    if (optionalBufferedImage == null) {
      optionalBufferedImage = generateBufferedImage();
    }

    return optionalBufferedImage;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ImmutableImage toImmutableImage() {
    return ImmutableImage.withPixels(pixels);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public byte[] toJpg() {
    final var byteArrayOutputStream = new ByteArrayOutputStream();
    final var imageWriter = ImageIO.getImageWritersByFormatName("jpg").next();
    final var imageWriteParam = imageWriter.getDefaultWriteParam();
    imageWriteParam.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
    imageWriteParam.setCompressionQuality(1.0F);

    try {
      imageWriter.setOutput(ImageIO.createImageOutputStream(byteArrayOutputStream));

      imageWriter.write(null, new IIOImage(generateJpgBufferedImage(), null, null), imageWriteParam);
      imageWriter.dispose();

      return byteArrayOutputStream.toByteArray();
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage toLeftRotatedImage() {
    return new MutableImage(pixels.toLeftRotatedMatrix());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public byte[] toPng() {
    final var byteArrayOutputStream = new ByteArrayOutputStream();

    try {
      ImageIO.write(toBufferedImage(), "png", byteArrayOutputStream);

      return byteArrayOutputStream.toByteArray();
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage toRepeatedImage(final int width, final int height) {
    final var image = MutableImage.withWidthAndHeightAndWhiteColor(width, height);

    final var sourceWidth = getWidth();
    final var sourceHeight = getHeight();

    for (var x = 1; x <= width; x++) {
      for (var y = 1; y <= height; y++) {
        image.setPixel(x, y, getPixel((x - 1) % sourceWidth + 1, (y - 1) % sourceHeight + 1));
      }
    }

    return image;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage toRightRotatedImage() {
    return new MutableImage(pixels.toRightRotatedMatrix());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage toScaledImage(final double factor) {
    Validator.assertThat(factor).thatIsNamed(LowerCaseVariableNameCatalog.FACTOR).isPositive();

    return toScaledImage(factor, factor);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage toScaledImage(final double widthFactor, final double heightFactor) {
    Validator.assertThat(widthFactor).thatIsNamed("width factor").isPositive();
    Validator.assertThat(heightFactor).thatIsNamed("height factor").isPositive();

    final var image = MutableImage.withWidthAndHeightAndWhiteColor(
      (int) (widthFactor * getWidth()),
      (int) (heightFactor * getHeight()));

    final var reziprocalWidthFactor = 1.0 / widthFactor;
    final var reziprocalHeightFactor = 1.0 / heightFactor;

    // sourceYs[y] := the source Image's y for the new Image's y
    final var sourceYs = new int[image.getHeight() + 1];
    for (var i = 1; i <= image.getHeight(); i++) {
      sourceYs[i] = (int) ((i - 1) * reziprocalHeightFactor) + 1;
    }

    for (var x = 1; x <= image.getWidth(); x++) {
      // sourceX := the source Image's x for the new Image's x
      final var sourceX = (int) ((x - 1) * reziprocalWidthFactor) + 1;

      for (var y = 1; y <= image.getHeight(); y++) {
        final var sourceY = sourceYs[y];
        image.setPixel(x, y, this.getPixel(sourceX, sourceY));
      }
    }

    return image;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IMutableImage<?> withAlphaValue(final double alphaValue) {
    final MutableMatrix<IColor> localPixels = MutableMatrix.createEmpty();
    for (final var r : pixels.getRows()) {
      localPixels.addRow(r.getViewOf(p -> p.withFloatingPointAlphaValue(alphaValue)));
    }

    return new MutableImage(localPixels);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IMutableImage<?> withWidthAndHeight(final int width, final int height) {
    return toScaledImage((double) width / getWidth(), (double) height / getHeight());
  }

  /**
   * @return a new Base64 JPG string of the current {@link MutableImage}
   */
  private String generateBase64JpgString() {
    return Base64.getEncoder().encodeToString(toJpg());
  }

  /**
   * @return a new Base64 PNG string of the current {@link MutableImage}
   */
  private String generateBase64PngString() {
    return Base64.getEncoder().encodeToString(toPng());
  }

  /**
   * @return a new {@link BufferedImage} of the current {@link MutableImage}
   */
  private BufferedImage generateBufferedImage() {
    final var bufferedImage = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_4BYTE_ABGR_PRE);
    for (var y = 0; y < getHeight(); y++) {
      for (var x = 0; x < getWidth(); x++) {
        final var pixel = pixels.getStoredAtOneBasedRowIndexAndColumnIndex(y + 1, x + 1);

        bufferedImage.setRGB(x, y, pixel.toAlphaRedGreenBlueInt());
      }
    }

    return bufferedImage;
  }

  /**
   * @return a new JPG {@link BufferedImage} of the current {@link MutableImage}
   */
  private BufferedImage generateJpgBufferedImage() {
    final var bufferedImage = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
    for (var y = 0; y < getHeight(); y++) {
      for (var x = 0; x < getWidth(); x++) {
        final var pixel = pixels.getStoredAtOneBasedRowIndexAndColumnIndex(y + 1, x + 1);

        bufferedImage.setRGB(x, y, pixel.toAlphaRedGreenBlueInt());
      }
    }

    return bufferedImage;
  }

  /**
   * @return a new pixel array specification of the current {@link MutableImage}
   */
  private ImmutableNode generatePixelArraySpecification() {
    return //
    ImmutableNode.withHeaderAndChildNodes(
      PIXEL_ARRAY_HEADER,
      ImmutableNode.withHeaderAndChildNode(PascalCaseVariableNameCatalog.WIDTH, getWidth()),
      ImmutableNode.withHeaderAndChildNode(PascalCaseVariableNameCatalog.HEIGHT, getHeight()),
      ImmutableNode.withHeaderAndChildNodes(
        PluralPascalCaseVariableNameCatalog.PIXELS,
        pixels.getViewOf(p -> ImmutableNode.withHeader(p.toHexadecimalStringWithAlphaValue()))));
  }

  /**
   * @return the pixel array specification of the current {@link MutableImage}
   */
  private ImmutableNode getPixelArraySpecification() {
    if (optionalPixelArraySpecification == null) {
      optionalPixelArraySpecification = generatePixelArraySpecification();
    }

    return optionalPixelArraySpecification;
  }

  /**
   * Removes the generated outputs of the current {@link MutableImage}.
   */
  private void removeGeneratedOutputs() {
    optionalBase64JpgString = null;
    optionalBase64PngString = null;
    optionalPixelArraySpecification = null;
    optionalBufferedImage = null;
  }
}
