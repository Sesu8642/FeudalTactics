// SPDX-License-Identifier: GPL-3.0-or-later

package de.sesu8642.feudaltactics.menu.extras.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.google.common.eventbus.EventBus;
import de.sesu8642.TranslationKeys;
import de.sesu8642.feudaltactics.ScreenNavigationController;
import de.sesu8642.feudaltactics.gameconfig.dagger.EnableLevelEditorProperty;
import de.sesu8642.feudaltactics.lib.gamestate.ScenarioMap;
import de.sesu8642.feudaltactics.lib.ingame.botai.Intelligence;
import de.sesu8642.feudaltactics.localization.LocalizationManager;
import de.sesu8642.feudaltactics.menu.common.dagger.MenuCamera;
import de.sesu8642.feudaltactics.menu.common.dagger.MenuViewport;
import de.sesu8642.feudaltactics.menu.common.ui.*;
import de.sesu8642.feudaltactics.menu.preferences.NagPreferencesDao;
import de.sesu8642.feudaltactics.shared.events.InitializeScenarioEvent;
import de.sesu8642.feudaltactics.shared.events.RegenerateMapEvent;
import de.sesu8642.feudaltactics.shared.events.moves.GameStartEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import javax.inject.Singleton;
import java.time.LocalDateTime;
import java.util.List;

import static com.badlogic.gdx.Application.ApplicationType.Android;

/**
 * {@link Screen} for displaying the extras menu.
 */
@Singleton
public class ExtrasMenuScreen extends GameScreen {

    private final EventBus eventBus;
    private final ScreenNavigationController screenNavigationController;
    private final boolean levelEditorEnabled;

    /**
     * Constructor.
     */
    @Inject
    public ExtrasMenuScreen(@MenuCamera OrthographicCamera camera, @MenuViewport Viewport viewport,
                            ExtrasMenuStage extrasMenuStage, EventBus eventBus,
                            ScreenNavigationController screenNavigationController,
                            @EnableLevelEditorProperty boolean levelEditorEnabled) {
        super(camera, viewport, extrasMenuStage);
        this.eventBus = eventBus;
        this.screenNavigationController = screenNavigationController;
        this.levelEditorEnabled = levelEditorEnabled;
        initUi(extrasMenuStage);
    }

    private void initUi(MenuStage stage) {
        final List<TextButton> buttons = stage.getButtons();
        int i = 0;
        if (levelEditorEnabled) {
            // level editor
            buttons.get(i++).addListener(new ExceptionLoggingChangeListener(() -> {
                screenNavigationController.transitionToEditorScreen();
                eventBus.post(new RegenerateMapEvent(null));
            }));
        }
        // achievements button
        buttons.get(i++).addListener(new ExceptionLoggingChangeListener(
            screenNavigationController::transitionToAchievementsScreen));
        // statistics button
        buttons.get(i++).addListener(new ExceptionLoggingChangeListener(
            screenNavigationController::transitionToHistoryAndStatisticsScreen));
        // back button
        buttons.get(i++).addListener(new ExceptionLoggingChangeListener(
            screenNavigationController::transitionToMainMenuScreen));
    }

}
