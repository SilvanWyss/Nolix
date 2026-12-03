/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.gui.background;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnrepresentingArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.web.cssmodel.ICssProperty;
import ch.nolix.system.element.base.AbstractElement;
import ch.nolix.system.graphic.color.Color;
import ch.nolix.system.graphic.color.ColorGradient;
import ch.nolix.system.graphic.image.ImmutableImage;
import ch.nolix.system.gui.cssmapper.CssPropertyMapper;
import ch.nolix.systemapi.graphic.color.IColor;
import ch.nolix.systemapi.graphic.color.IColorGradient;
import ch.nolix.systemapi.graphic.image.Image;
import ch.nolix.systemapi.gui.background.BackgroundType;
import ch.nolix.systemapi.gui.background.IBackground;
import ch.nolix.systemapi.gui.guiproperty.ImageApplication;

/**
 * @author Silvan Wyss
 */
public final class Background extends AbstractElement implements IBackground {
  public static final Background TRANSPARENT_BACKGROUND = new Background();

  public static final ImageApplication DEFAULT_IMAGE_APPLICATION = ImageApplication.SCALE_TO_FRAME;

  private static final String COLOR_HEADER = "Color";

  private static final String COLOR_GRADIENT_HEADER = "ColorGradient";

  private static final String IMAGE_HEADER = "Image";

  private static final String TRANSPARENCY_HEADER = "Transparency";

  private static final CssPropertyMapper CSS_PROPERTY_MAPPER = new CssPropertyMapper();

  private final IColor color;

  private final IColorGradient colorGradient;

  private final Image image;

  private final ImageApplication imageApplication;

  /**
   * Creates a new {@link Background}.
   */
  private Background() {
    color = null;
    colorGradient = null;
    image = null;
    imageApplication = null;
  }

  /**
   * Creates a new {@link Background} with the given color.
   * 
   * @param color
   */
  private Background(final IColor color) {
    Validator.assertThat(color).thatIsNamed(IColor.class).isNotNull();

    this.color = color;
    colorGradient = null;
    image = null;
    imageApplication = null;
  }

  /**
   * Creates a new {@link Background} with the given colorGradient.
   * 
   * @param colorGradient
   */
  private Background(final IColorGradient colorGradient) {
    Validator.assertThat(colorGradient).thatIsNamed(IColorGradient.class).isNotNull();

    color = null;
    this.colorGradient = colorGradient;
    image = null;
    imageApplication = null;
  }

  /**
   * Creates a new {@link Background} with the given image and imageApplication.
   * 
   * @param image
   * @param imageApplication
   */
  private Background(final Image image, final ImageApplication imageApplication) {
    Validator.assertThat(image).thatIsNamed(Image.class).isNotNull();
    Validator.assertThat(imageApplication).thatIsNamed(ImageApplication.class).isNotNull();

    color = null;
    colorGradient = null;
    this.image = image;
    this.imageApplication = imageApplication;
  }

  /**
   * @param specification
   * @return a new {@link Background} from the given specification
   * @throws RuntimeException if the given specification does not represent a
   *                          {@link Background}
   */
  public static Background fromSpecification(final Node<?> specification) {
    final var childNode = specification.getStoredFirstChildNode();

    return //
    switch (childNode.getHeader()) {
      case COLOR_HEADER ->
        withColor(Color.fromSpecification(childNode));
      case COLOR_GRADIENT_HEADER ->
        withColorGradient(ColorGradient.fromSpecification(childNode));
      case IMAGE_HEADER ->
        withImageAndImageApplication(
          ImmutableImage.fromSpecification(specification.getStoredChildNodeAtOneBasedIndex(1)),
          ImageApplication.fromSpecification(specification.getStoredChildNodeAtOneBasedIndex(2)));
      case TRANSPARENCY_HEADER ->
        TRANSPARENT_BACKGROUND;
      default ->
        throw createExceptionForSpecificationDoesNotSpecifyBackground(specification);
    };
  }

  /**
   * @param color
   * @return a new {@link Background} with the given color
   */
  public static Background withColor(final IColor color) {
    return new Background(color);
  }

  /**
   * @param colorGradient
   * @return a new {@link Background} with the given colorGradient
   */
  public static Background withColorGradient(final IColorGradient colorGradient) {
    return new Background(colorGradient);
  }

  /**
   * @param image
   * @return a new {@link Background} with the given image
   */
  public static Background withImage(final Image image) {
    return withImageAndImageApplication(image, DEFAULT_IMAGE_APPLICATION);
  }

  /**
   * @param image
   * @param imageApplication
   * @return a new {@link Background} with the given image and imageApplication
   */
  public static Background withImageAndImageApplication(
    final Image image,
    final ImageApplication imageApplication) {
    return new Background(image, imageApplication);
  }

  /**
   * @param specification
   * @return a new {@link UnrepresentingArgumentException} for the given
   *         specification that does not specify a {@link Background}
   */
  private static UnrepresentingArgumentException createExceptionForSpecificationDoesNotSpecifyBackground(
    final Node<?> specification) {
    return //
    UnrepresentingArgumentException.forArgumentAndArgumentNameAndType(
      specification,
      LowerCaseVariableNameCatalog.SPECIFICATION,
      Background.class);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<Node<?>> getAttributes() {
    return //
    switch (getType()) {
      case COLOR ->
        LinkedList.withElement(getColor().getSpecification());
      case COLOR_GRADIENT ->
        LinkedList.withElement(getColorGradient().getSpecification());
      case IMAGE ->
        LinkedList.withElement(
          getImage().getSpecification().withNewHeader(IMAGE_HEADER),
          ImmutableNode.fromEnum(getImageApplication()));
      case TRANSPARENCY ->
        LinkedList.withElement(ImmutableNode.withHeader(TRANSPARENCY_HEADER));
      default ->
        throw InvalidArgumentException.forArgument(this);
    };
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IColor getColor() {
    assertIsColor();

    return color;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IColorGradient getColorGradient() {
    assertIsColorGradient();

    return colorGradient;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Image getImage() {
    assertIsImage();

    return image;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ImageApplication getImageApplication() {
    assertIsImage();

    return imageApplication;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public BackgroundType getType() { // NOSONAR: The type of a Background is determined by all of its other attributes.
    if (isColor()) {
      return BackgroundType.COLOR;
    }

    if (isColorGradient()) {
      return BackgroundType.COLOR_GRADIENT;
    }

    if (isImage()) {
      return BackgroundType.IMAGE;
    }

    return BackgroundType.TRANSPARENCY;
  }

  /**
   * @return true if the current {@link Background} is a color, false otherwise
   */
  public boolean isColor() {
    return color != null;
  }

  /**
   * @return true if the current {@link Background} is a color gradient, false
   *         otherwise
   */
  public boolean isColorGradient() {
    return colorGradient != null;
  }

  /**
   * @return true if the current {@link Background} is an image, false otherwise
   */
  public boolean isImage() {
    return image != null;
  }

  /**
   * @return true if the current {@link Background} is transparent, false
   *         otherwise
   */
  public boolean isTransparent() {
    return !isColor() && !isColorGradient() && !isImage();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<ICssProperty> toCssProperties() {
    return CSS_PROPERTY_MAPPER.mapBackgroundToCssProperties(this);
  }

  /**
   * @throws RuntimeException if the current {@link Background} is not a color
   */
  private void assertIsColor() {
    if (!isColor()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeType(this, IColor.class);
    }
  }

  /**
   * @throws RuntimeException if the current {@link Background} is not a color
   *                          gradient
   */
  private void assertIsColorGradient() {
    if (!isColorGradient()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeType(this, IColorGradient.class);
    }
  }

  /**
   * @throws RuntimeException if the current {@link Background} is not an image
   */
  private void assertIsImage() {
    if (!isImage()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeType(this, Image.class);
    }
  }
}
