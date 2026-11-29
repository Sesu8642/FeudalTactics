// SPDX-License-Identifier: GPL-3.0-or-later

// SPDX-License-Identifier: GPL-3.0-or-later

package de.sesu8642.feudaltactics.menu.extras.ui;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.google.common.collect.ImmutableList;
import de.sesu8642.TranslationKeys;
import de.sesu8642.feudaltactics.gameconfig.dagger.EnableLevelEditorProperty;
import de.sesu8642.feudaltactics.gameconfig.dagger.VersionProperty;
import de.sesu8642.feudaltactics.localization.LocalizationManager;
import de.sesu8642.feudaltactics.menu.common.dagger.MenuBackgroundCamera;
import de.sesu8642.feudaltactics.menu.common.dagger.MenuBackgroundRenderer;
import de.sesu8642.feudaltactics.menu.common.dagger.MenuViewport;
import de.sesu8642.feudaltactics.menu.common.ui.MenuStage;
import de.sesu8642.feudaltactics.menu.common.ui.SkinConstants;
import de.sesu8642.feudaltactics.platformspecific.PlatformInsetsProvider;
import de.sesu8642.feudaltactics.renderer.MapRenderer;

import javax.inject.Inject;
import javax.inject.Singleton;
import java.util.List;

/**
 * Stage for the extras menu section.
 */
@Singleton
public class ExtrasMenuStage extends MenuStage {

    private static final List<String> BUTTON_TEXTS_KEYS = ImmutableList.of(TranslationKeys.MENU_BUTTON_LEVEL_EDITOR,
        TranslationKeys.MENU_BUTTON_ACHIEVEMENTS, TranslationKeys.MENU_BUTTON_GAME_HISTORY, TranslationKeys.MENU_BUTTON_BACK);
    private static final List<String> BUTTON_TEXTS_KEYS_WITHOUT_LEVEL_EDITOR =
        ImmutableList.of(TranslationKeys.MENU_BUTTON_ACHIEVEMENTS, TranslationKeys.MENU_BUTTON_GAME_HISTORY, TranslationKeys.MENU_BUTTON_BACK);

    @Inject
    public ExtrasMenuStage(@MenuViewport Viewport viewport,
                           @MenuBackgroundCamera OrthographicCamera camera, PlatformInsetsProvider platformInsetsProvider,
                           @MenuBackgroundRenderer MapRenderer mapRenderer, Skin skin,
                           @VersionProperty String gameVersion, @EnableLevelEditorProperty boolean levelEditorEnabled,
                           LocalizationManager localizationManager) {
        super(viewport, levelEditorEnabled ? BUTTON_TEXTS_KEYS : BUTTON_TEXTS_KEYS_WITHOUT_LEVEL_EDITOR, camera,
            platformInsetsProvider, mapRenderer, skin, localizationManager);
        final Label bottomRightLabel = new Label(String.format("%s %s",
            localizationManager.localizeText(TranslationKeys.MENU_LABEL_VERSION), gameVersion),
            skin.get(SkinConstants.FONT_OVERLAY, LabelStyle.class));
        getBottomTable().add(bottomRightLabel);
    }
}
