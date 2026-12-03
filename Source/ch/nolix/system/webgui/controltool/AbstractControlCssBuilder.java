/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.controltool;

import java.util.Locale;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.web.cssmodel.CssProperty;
import ch.nolix.base.web.cssmodel.CssRule;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.baseapi.web.csscatalog.CssPropertyNameCatalog;
import ch.nolix.baseapi.web.cssmodel.ICssProperty;
import ch.nolix.baseapi.web.cssmodel.ICssRule;
import ch.nolix.system.gui.cssmapper.CssPropertyMapper;
import ch.nolix.systemapi.webgui.controlstyle.ControlStyle;
import ch.nolix.systemapi.webgui.controltool.IControlCssBuilder;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.webguiproperty.ControlState;

/**
 * @author Silvan Wyss
 * @param <C> the type of the {@link Control} of a
 *            {@link AbstractControlCssBuilder}.
 * @param <S> the type of the {@link ControlStyle}s of the {@link Control} of a
 *            {@link AbstractControlCssBuilder}.
 */
public abstract class AbstractControlCssBuilder<C extends Control<C, S>, S extends ControlStyle<S>>
implements IControlCssBuilder<C, S> {
  private static final CssPropertyMapper CSS_PROPERTY_MAPPER = new CssPropertyMapper();

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<ICssRule> createCssRulesForControl(final C control) {
    final ILinkedList<ICssRule> cssRules = LinkedList.createEmpty();
    fillUpAllStateCssRulesIntoList(cssRules, control);
    fillUpBaseCssRulesIntoList(cssRules, control);
    fillUpHoverCssRulesIntoList(cssRules, control);
    fillUpFocusCssRulesIntoList(cssRules, control);

    return cssRules;
  }

  /**
   * Adds the additional CSS rules of the given control for all states to the
   * given list.
   * 
   * @param control
   * @param list
   */
  protected abstract void fillUpAdditionalCssRulesForControlAndAllStatesIntoList(
    C control,
    ILinkedList<? super ICssRule> list);

  /**
   * Adds the additional CSS rules of the given control for the given state to the
   * given list.
   * 
   * @param control
   * @param state
   * @param list
   */
  protected abstract void fillUpAdditionalCssRulesForControlAndStateIntoList(
    C control,
    ControlState state,
    ILinkedList<? super ICssRule> list);

  /**
   * Adds the CSS properties of the given control for all states to the given
   * list.
   * 
   * @param control
   * @param list
   */
  protected abstract void fillUpCssPropertiesForControlAndAllStatesIntoList(
    C control,
    ILinkedList<ICssProperty> list);

  /**
   * Adds the CSS properties of the given control for the given state to the given
   * list.
   * 
   * @param control
   * @param state
   * @param list
   */
  protected abstract void fillUpCssPropertiesForControlAndStateIntoList(
    C control,
    ControlState state,
    ILinkedList<ICssProperty> list);

  /**
   * Adds the CSS rules of the given control for all states to the given list.
   * 
   * @param list
   * @param control
   */
  private void fillUpAllStateCssRulesIntoList(final ILinkedList<ICssRule> list, final C control) {
    final var allStateSelectorPrefix = getCssSelectorForControlAndAllStates(control);
    final ILinkedList<ICssRule> allStateCssRules = LinkedList.createEmpty();
    fillUpCssRulesForControlAndAllStatesIntoList(control, allStateCssRules);
    for (final var r : allStateCssRules) {
      list.addAtEnd(r.withPrefixedSelector(allStateSelectorPrefix + StringCatalog.SPACE));
    }
  }

  /**
   * Adds the CSS rules of the given control for the base state to the given list.
   * 
   * @param list
   * @param control
   */
  private void fillUpBaseCssRulesIntoList(final ILinkedList<ICssRule> list, final C control) {
    final var baseSelectorPrefix = getCssSelectorForControlAndState(control, ControlState.BASE);
    final ILinkedList<ICssRule> baseCssRules = LinkedList.createEmpty();
    fillUpCssRulesForControlAndStateIntoList(control, ControlState.BASE, baseCssRules);
    for (final var r : baseCssRules) {
      list.addAtEnd(r.withPrefixedSelector(baseSelectorPrefix + StringCatalog.SPACE));
    }
  }

  /**
   * Adds the CSS rules of the given control for all states without selector
   * prefix to the given list.
   * 
   * @param control
   * @param list
   */
  private void fillUpCssRulesForControlAndAllStatesIntoList(
    final C control,
    final ILinkedList<ICssRule> list) {
    list.addAtEnd(getCssRuleForControlAndAllStates(control));

    fillUpAdditionalCssRulesForControlAndAllStatesIntoList(control, list);
  }

  /**
   * Adds the CSS rules of the given control for the given state without selector
   * prefix to the given list.
   * 
   * @param control
   * @param state
   * @param list
   */
  private void fillUpCssRulesForControlAndStateIntoList(
    final C control,
    final ControlState state,
    final ILinkedList<ICssRule> list) {
    list.addAtEnd(getCssRuleForControlAndState(control, state));

    fillUpAdditionalCssRulesForControlAndStateIntoList(control, state, list);
  }

  /**
   * Adds the CSS rules of the given control for the focus state to the given
   * list.
   * 
   * @param list
   * @param control
   */
  private void fillUpFocusCssRulesIntoList(final ILinkedList<ICssRule> list, final C control) {
    final var focusSelectorPrefix = getCssSelectorForControlAndState(control, ControlState.FOCUS);
    final ILinkedList<ICssRule> focusCssRules = LinkedList.createEmpty();
    fillUpCssRulesForControlAndStateIntoList(control, ControlState.FOCUS, focusCssRules);
    for (final var r : focusCssRules) {
      list.addAtEnd(r.withPrefixedSelector(focusSelectorPrefix + StringCatalog.SPACE));
    }
  }

  /**
   * Adds the CSS rules of the given control for the hover state to the given
   * list.
   * 
   * @param list
   * @param control
   */
  private void fillUpHoverCssRulesIntoList(final ILinkedList<ICssRule> list, final C control) {
    final var hoverSelectorPrefix = getCssSelectorForControlAndState(control, ControlState.HOVER);
    final ILinkedList<ICssRule> hoverCssRules = LinkedList.createEmpty();
    fillUpCssRulesForControlAndStateIntoList(control, ControlState.HOVER, hoverCssRules);
    for (final var r : hoverCssRules) {
      list.addAtEnd(r.withPrefixedSelector(hoverSelectorPrefix + StringCatalog.SPACE));
    }
  }

  /**
   * Adds the mandatory CSS properties of the given control for the given state to
   * the given list.
   * 
   * @param control
   * @param state
   * @param list
   */
  private void fillUpMandatoryCssPropertiesForControlAndStateIntoList(
    final C control,
    final ControlState state,
    final ILinkedList<ICssProperty> list) {
    final var style = control.getStoredStyle();

    list.addAtEnd(
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_RADIUS,
        style.getCornerRadiusWhenHasState(state) + "px"),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_STYLE,
        "solid"),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_LEFT_WIDTH,
        String.valueOf(style.getLeftBorderThicknessWhenHasState(state)) + "px"),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_LEFT_COLOR,
        CssValueMapper.mapColorToCssValue(style.getLeftBorderColorWhenHasState(state))),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.PADDING_LEFT,
        CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
          style.getLeftPaddingWhenHasState(state),
          "vw")),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_RIGHT_WIDTH,
        String.valueOf(style.getRightBorderThicknessWhenHasState(state)) + "px"),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_RIGHT_COLOR,
        CssValueMapper.mapColorToCssValue(style.getRightBorderColorWhenHasState(state))),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.PADDING_RIGHT,
        CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
          style.getRightPaddingWhenHasState(state),
          "vw")),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_TOP_WIDTH,
        String.valueOf(style.getTopBorderThicknessWhenHasState(state)) + "px"),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_TOP_COLOR,
        CssValueMapper.mapColorToCssValue(style.getTopBorderColorWhenHasState(state))),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.PADDING_TOP,
        CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
          style.getTopPaddingWhenHasState(state),
          "vw")),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_BOTTOM_WIDTH,
        String.valueOf(style.getBottomBorderThicknessWhenHasState(state)) + "px"),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.BORDER_BOTTOM_COLOR,
        CssValueMapper.mapColorToCssValue(style.getBottomBorderColorWhenHasState(state))),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.PADDING_BOTTOM,
        CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
          style.getBottomPaddingWhenHasState(state),
          "vw")));

    list.addAtEnd(style.getBackgroundWhenHasState(state).toCssProperties());
  }

  /**
   * Adds the optional CSS properties of the given control for the given state to
   * the given list.
   * 
   * @param control
   * @param state
   * @param list
   */
  private void fillUpOptionalCssPropertiesForControlAndStateIntoList(
    final C control,
    final ControlState state,
    final ILinkedList<ICssProperty> list) {
    var style = control.getStoredStyle();

    if (style.definesWidthForState(state)) {
      list.addAtEnd(
        CssProperty.withNameAndValue(
          CssPropertyNameCatalog.WIDTH,
          CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
            style.getWidthForState(state),
            "vw")));
    }

    if (style.definesHeightForState(state)) {
      list.addAtEnd(
        CssProperty.withNameAndValue(
          CssPropertyNameCatalog.HEIGHT,
          CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
            style.getHeightForState(state),
            "vh")));
    }
  }

  /**
   * @param control
   * @return the CSS properties of the given control for all states
   */
  private ExtendedIterable<ICssProperty> getCssPropertiesForControlAndAllStates(final C control) {
    final ILinkedList<ICssProperty> cssPropertiesForBaseState = LinkedList.createEmpty();

    onOwnFillUpCssPropertiesForControlAndAllStatesIntoList(control, cssPropertiesForBaseState);

    return cssPropertiesForBaseState;
  }

  /**
   * @param control
   * @param state
   * @return the CSS properties of the given control for the given state
   */
  private ExtendedIterable<ICssProperty> getCssPropertiesForControlAndState(final C control, final ControlState state) {
    final ILinkedList<ICssProperty> cssProperties = LinkedList.createEmpty();

    onOwnFillUpCssPropertiesForControlAndStateIntoList(control, state, cssProperties);

    return cssProperties;
  }

  /**
   * @param control
   * @return the CSS rule of the given control for all states
   */
  private final ICssRule getCssRuleForControlAndAllStates(final C control) {
    return //
    CssRule.withSelectorAndProperties(
      StringCatalog.EMPTY_STRING,
      getCssPropertiesForControlAndAllStates(control));
  }

  /**
   * @param control
   * @param state
   * @return the CSS rule of the given control for the given state
   */
  private final ICssRule getCssRuleForControlAndState(final C control, final ControlState state) {
    return //
    CssRule.withSelectorAndProperties(
      StringCatalog.EMPTY_STRING,
      getCssPropertiesForControlAndState(control, state));
  }

  /**
   * @param control
   * @return the CSS selector of the given control for all states
   */
  private String getCssSelectorForControlAndAllStates(final C control) {
    return "#" + control.getInternalId();
  }

  /**
   * @param control
   * @param state
   * @return the CSS selector of the given control for the given state
   */
  private String getCssSelectorForControlAndState(final C control, final ControlState state) {
    return //
    switch (state) {
      case BASE ->
        "#" + control.getInternalId();
      case FOCUS ->
        "#" + control.getInternalId() + ":focus";
      case HOVER ->
        "#" + control.getInternalId() + ":hover";
      default ->
        throw InvalidArgumentException.forArgument(state);
    };
  }

  /**
   * @param control
   * @param state
   * @return the font weight CSS property of the given control for the given state
   */
  private ICssProperty getFontWeightCssPropertyForControlAndState(final C control, final ControlState state) {
    final var style = control.getStoredStyle();
    final var boldTextFlag = style.getBoldTextFlagWhenHasState(state);

    if (!boldTextFlag) {
      return CssProperty.withNameAndValue("font-weight", "normal");
    }

    return CssProperty.withNameAndValue("font-weight", "bold");
  }

  /**
   * Adds the CSS properties of the given control for all states that the current
   * {@link AbstractControlCssBuilder} defines itself to the given list.
   * 
   * @param control
   * @param list
   */
  private void onOwnFillUpCssPropertiesForControlAndAllStatesIntoList(
    final C control,
    final ILinkedList<ICssProperty> list) {
    final var presence = control.getPresence();

    switch (presence) {
      case VISIBLE:
        // Does nothing. Since presence is configured for all states, the Control will
        // be visible per default.
        break;
      case INVISIBLE:
        list.addAtEnd(CssProperty.withNameAndValue("visibility", "hidden"));
        break;
      case COLLAPSED:
        list.addAtEnd(CssProperty.withNameAndValue("display", "none"));
        break;
      default:
        throw InvalidArgumentException.forArgument(presence);
    }

    if (control.hasMinWidth()) {
      list.addAtEnd(
        CssProperty.withNameAndValue(
          CssPropertyNameCatalog.MIN_WIDTH,
          CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
            control.getMinWidth(),
            "vw")));
    }

    if (control.hasMinHeight()) {
      list.addAtEnd(
        CssProperty.withNameAndValue(
          CssPropertyNameCatalog.MIN_HEIGHT,
          CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
            control.getMinHeight(),
            "vh")));
    }

    if (control.hasMaxWidth()) {
      list.addAtEnd(
        CssProperty.withNameAndValue(
          CssPropertyNameCatalog.MAX_WIDTH,
          CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
            control.getMaxWidth(),
            "vw")));
    }

    if (control.hasMaxHeight()) {
      list.addAtEnd(
        CssProperty.withNameAndValue(
          CssPropertyNameCatalog.MAX_HEIGHT,
          CssValueMapper.mapRelativeOrAbsoluteIntToCssValue(
            control.getMaxHeight(),
            "vh")));
    }

    list.addAtEnd(
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.CURSOR,
        control.getCursorIcon().toCssValue()));

    fillUpCssPropertiesForControlAndAllStatesIntoList(control, list);
  }

  /**
   * Adds the CSS properties of the given control for the given state that the
   * current {@link AbstractControlCssBuilder} defines itself to the given list.
   * 
   * @param control
   * @param state
   * @param list
   */
  private void onOwnFillUpCssPropertiesForControlAndStateIntoList(
    final C control,
    final ControlState state,
    final ILinkedList<ICssProperty> list) {
    final var style = control.getStoredStyle();
    final var opacity = style.getOpacityWhenHasState(state);

    if (opacity < 1.0) {
      list.addAtEnd(
        CssProperty.withNameAndValue(
          CssPropertyNameCatalog.OPACITY,
          opacity));
    }

    final var cornerShadows = style.getCornerShadowsWhenHasState(state);

    final var cornerShadowCssProperty = //
    CSS_PROPERTY_MAPPER.mapCornerShadowsToOptionalCssProperty(cornerShadows);

    if (cornerShadowCssProperty.isPresent()) {
      list.addAtEnd(cornerShadowCssProperty.get());
    }

    list.addAtEnd(
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.COLOR,
        CssValueMapper.mapColorToCssValue(style.getTextColorWhenHasState(state))),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.FONT_FAMILY,
        style.getFontWhenHasState(state).getCode().toLowerCase(Locale.ENGLISH)),
      CssProperty.withNameAndValue(
        CssPropertyNameCatalog.FONT_SIZE,
        String.valueOf(style.getTextSizeWhenHasState(state)) + "px"),
      getFontWeightCssPropertyForControlAndState(control, state));

    if (style.definesTextLineDecorationForState(state)) {
      list.addAtEnd(CSS_PROPERTY_MAPPER.mapLineDecorationToCssProperty(style.getTextLineDecorationWhenHasState(state)));
    }

    fillUpOptionalCssPropertiesForControlAndStateIntoList(control, state, list);
    fillUpMandatoryCssPropertiesForControlAndStateIntoList(control, state, list);
    fillUpCssPropertiesForControlAndStateIntoList(control, state, list);
  }
}
