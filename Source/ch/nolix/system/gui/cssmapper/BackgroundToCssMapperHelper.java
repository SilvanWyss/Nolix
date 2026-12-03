/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.gui.cssmapper;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.web.cssmodel.CssProperty;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.web.csscatalog.CssPropertyNameCatalog;
import ch.nolix.baseapi.web.cssmodel.ICssProperty;
import ch.nolix.systemapi.graphic.color.IColorGradient;
import ch.nolix.systemapi.graphic.graphicproperty.Direction;
import ch.nolix.systemapi.gui.background.IBackground;
import ch.nolix.systemapi.gui.guiproperty.ImageApplication;

/**
 * @author Silvan Wyss
 */
public final class BackgroundToCssMapperHelper {
  private static final CssProperty TRANSPARENT_BACKGROUND_CSS_PROPERTY = //
  CssProperty.withNameAndValue(CssPropertyNameCatalog.BACKGROUND, "none");

  private static final CssValueMapper CSS_VALUE_MAPPER = new CssValueMapper();

  public static final ImmutableList<ICssProperty> TRANSPARENT_BACKGROUND_CSS_PROPERTIES = ImmutableList
    .withElements(TRANSPARENT_BACKGROUND_CSS_PROPERTY);

  /**
   * Prevents that an instance of the {@link BackgroundToCssMapperHelper} can be
   * created.
   */
  private BackgroundToCssMapperHelper() {
  }

  /**
   * @param colorGradient
   * @return the CSS degree code of the given colorGradient
   */
  private static String getDegreeCodeOfColorGradient(final IColorGradient colorGradient) {
    return getDegreeOfColorGradient(colorGradient) + "deg";
  }

  /**
   * @param colorGradient
   * @return the degree of the given colorGradient
   */
  private static int getDegreeOfColorGradient(final IColorGradient colorGradient) {
    return getDegreeOfDirection(colorGradient.getDirection());
  }

  /**
   * @param direction
   * @return the degree of the given direction
   */
  private static int getDegreeOfDirection(final Direction direction) {
    return //
    switch (direction) {
      case VERTICAL ->
        180;
      case HORIZONTAL ->
        90;
      case DIAGONAL_LEFT_DOWN ->
        135;
      case DIAGONAL_LEFT_UP ->
        45;
      default ->
        throw InvalidArgumentException.forArgument(direction);
    };
  }

  /**
   * @param background
   * @return the CSS properties for the given background, that is a color
   */
  public static ExtendedIterable<ICssProperty> mapBackgroundToCssPropertiesWhenIsColor(final IBackground background) {
    final var color = background.getColor();
    final var colorCssValue = CSS_VALUE_MAPPER.mapColorToCssValue(color);
    final var backgroundCssProperty = CssProperty.withNameAndValue(CssPropertyNameCatalog.BACKGROUND, colorCssValue);

    return ImmutableList.withElements(backgroundCssProperty);
  }

  /**
   * @param background
   * @return the CSS properties for the given background, that is a color gradient
   */
  public static ExtendedIterable<ICssProperty> mapBackgroundToCssPropertiesWhenIsColorGradient(
    final IBackground background) {
    final var colorGradient = background.getColorGradient();
    final var degreeCode = getDegreeCodeOfColorGradient(colorGradient);
    final var color1CssValue = CSS_VALUE_MAPPER.mapColorToCssValue(colorGradient.getColor1());
    final var color2CssValue = CSS_VALUE_MAPPER.mapColorToCssValue(colorGradient.getColor2());
    final var linearGradientCode = "linear-gradient(" + degreeCode + "," + color1CssValue + "," + color2CssValue + ")";

    final var backgroundCssProperty = //
    CssProperty.withNameAndValue(CssPropertyNameCatalog.BACKGROUND, linearGradientCode);

    return ImmutableList.withElements(backgroundCssProperty);
  }

  /**
   * @param background
   * @return the CSS properties for the given background, that is an image
   */
  public static ExtendedIterable<ICssProperty> mapBackgroundToCssPropertiesWhenIsImage(final IBackground background) {
    final var image = background.getImage();
    final var imageCode = "data:image/jpeg;base64," + image.toBase64Jpg();
    final var imageUrl = "url('" + imageCode + "')";

    final var backgroundImageCssProperty = //
    CssProperty.withNameAndValue(CssPropertyNameCatalog.BACKGROUND_IMAGE, imageUrl);

    final var imageApplication = background.getImageApplication();
    final var backgroundRepeatCssProperty = mapImageApplicationToBackgroundRepeatCssProperty(imageApplication);

    return ImmutableList.withElements(backgroundImageCssProperty, backgroundRepeatCssProperty);
  }

  /**
   * @param imageApplication
   * @return the background-repeat CSS property for the given imageApplication
   */
  public static ICssProperty mapImageApplicationToBackgroundRepeatCssProperty(final ImageApplication imageApplication) {
    return //
    switch (imageApplication) {
      case SCALE_TO_FRAME ->
        CssProperty.withNameAndValue(CssPropertyNameCatalog.BACKGROUND_SIZE, "100% 100%");
      case REPEAT ->
        CssProperty.withNameAndValue("background-repeat", "repeat");
      default ->
        throw InvalidArgumentException.forArgument(imageApplication);
    };
  }
}
