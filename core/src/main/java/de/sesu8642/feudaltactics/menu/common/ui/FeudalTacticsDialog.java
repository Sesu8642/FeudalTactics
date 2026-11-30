// SPDX-License-Identifier: GPL-3.0-or-later

package de.sesu8642.feudaltactics.menu.common.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * Parent class for all {@link Dialog}s in the game. Applies sane settings and
 * handles responsiveness.
 */
public class FeudalTacticsDialog extends DialogWithButtonGroup {

    private static final float DIALOG_PADDING = 20;
    private static final float DIALOG_LABEL_MAX_WIDTH = Gdx.graphics.getDensity() * 1200;

    private final Skin skin;

    /**
     * Constructor.
     *
     * @param skin game skin
     */
    public FeudalTacticsDialog(Skin skin) {
        super("", skin);
        this.skin = skin;
        getColor().a = 0; // fixes pop-in; see https://github.com/libgdx/libgdx/issues/3920
        pad(DIALOG_PADDING);
    }

    /**
     * Adds a headline with the given text to the dialog.
     */
    public FeudalTacticsDialog headline(String text) {
        return addLabel(text, SkinConstants.FONT_DIALOG_HEADLINE);
    }

    @Override
    public FeudalTacticsDialog text(String text) {
        return addLabel(text, SkinConstants.FONT_OVERLAY);
    }

    @Override
    public FeudalTacticsDialog button(String text, Object param) {
        final TextButton button = ButtonFactory.createTextButton(text, skin);
        button(button, param);
        return this;
    }

    @Override
    public void hide() {
        hide(null);
    }

    /**
     * Adds a table to the dialog fluent style.
     *
     * @param data data to be displayed in the table; outer list = rows, inner list
     *             = cols
     * @return this dialog
     */
    public FeudalTacticsDialog addTable(List<List<String>> data) {
        final Table dataTable = new Table();
        final int columnCount = data.isEmpty() ? 0 : data.get(0).size();
        final float tableWidth = Math.min(DIALOG_LABEL_MAX_WIDTH,
            Gdx.graphics.getWidth() - 2 * DIALOG_PADDING - columnCount * 10);
        dataTable.defaults().pad(5);
        for (List<String> rowContent : data) {
            for (int columnIndex = 0; columnIndex < rowContent.size(); columnIndex++) {
                final Label responsiveLabel = new Label(rowContent.get(columnIndex),
                    skin.get(SkinConstants.FONT_OVERLAY, LabelStyle.class));
                responsiveLabel.setWrap(true);
                responsiveLabel.setAlignment(columnIndex == 0 ? Align.left : Align.center);
                final float columnWidth = columnCount == 1 ? tableWidth
                    : tableWidth * (columnIndex == 0 ? 0.34F : 0.66F / (columnCount - 1));
                dataTable.add(responsiveLabel).width(columnWidth);
            }
            dataTable.row();
        }
        getContentTable().add(dataTable);
        getContentTable().row();
        return this;
    }

    /**
     * Adds an image of a button from the skin to the dialog fluent style.
     *
     * @param spriteName name of the button in the skin
     * @return this dialog
     */
    public FeudalTacticsDialog addButtonImage(String spriteName) {
        final Sprite sprite = skin.getSprite(spriteName);
        final Image image = new Image(sprite);
        image.setColor(skin.getColor(SkinConstants.COLOR_HIGHLIGHT2));
        getContentTable().add(image).size(Value.percentWidth(0.2F, getContentTable()));
        getContentTable().row();
        return this;
    }

    /**
     * Adds an image of a button from the skin to the dialog fluent style.
     *
     * @param textureName name of the button in the skin
     * @return this dialog
     */
    public FeudalTacticsDialog addTextureImage(String textureName) {
        final Sprite sprite = skin.getSprite(textureName);
        addSpriteImage(sprite);
        return this;
    }

    /**
     * Adds an image of a sprite to the dialog fluent style.
     *
     * @return this dialog
     */
    public FeudalTacticsDialog addSpriteImage(Sprite sprite) {
        final Image image = new Image(sprite);
        getContentTable().add(image).size(Value.percentWidth(0.2F, getContentTable()));
        getContentTable().row();
        return this;
    }

    private @NonNull FeudalTacticsDialog addLabel(String text, String labelStyleName) {
        final Label responsiveLabel = new Label(text, skin.get(labelStyleName, LabelStyle.class));

        responsiveLabel.setWrap(true);
        getContentTable().add(responsiveLabel)
            .width(Math.min(DIALOG_LABEL_MAX_WIDTH, Gdx.graphics.getWidth() - 2 * DIALOG_PADDING));
        getContentTable().row();
        return this;
    }

}
