package com.PortakalMini.Components.Canvas;

import java.util.List;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;

import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Services.Render.RenderJob;

public class CanvasDropdown extends CanvasObject implements CanvasButtonMouseEvents {
    private CanvasButton canvasButton;
    private CanvasGrid canvasGrid;
    private Vector2 size;
    private int optionCount;
    private boolean open = false;
    private boolean selected = false;
    private String selectedOption;

    public CanvasDropdown(
        Transform transform,
        Vector2 sizes,
        Vector2 pivot,
        String dropDownText,
        List<String> optionTexts,
        CanvasActionListener actionListener
    ) {
        super(transform, pivot, actionListener);
        this.size = sizes == null ? new Vector2(0.2, 0.05) : new Vector2(sizes);
        this.optionCount = optionTexts == null ? 0 : optionTexts.size();
        this.canvasButton = new CanvasButton(
            new Transform(),
            new Vector2(0.5f, 0.5f),
            this.size,
            null,
            new CanvasText(
                new Transform(),
                new Vector2(0.5f, 0.5f),
                dropDownText,
                defaultFont()
            ),
            this
        );
        canvasButton.setLayer(getLayer());
        addChild(canvasButton);

        this.canvasGrid = new CanvasGrid(
            new Transform(),
            new Vector2(),
            new Vector2(this.size.x, this.size.y * Math.max(1, this.optionCount)),
            new CanvasGridLayout(
                Math.max(1, this.optionCount),
                1,
                0
            )
        );
        canvasGrid.setLayer(getLayer());
        addChild(canvasGrid);

        for (String optionText : optionTexts == null ? List.<String>of() : optionTexts) {
            CanvasButton optionButton = new CanvasButton(
                new Transform(),
                new Vector2(0.5f, 0.5f),
                this.size,
                null,
                new CanvasText(
                    new Transform(),
                    new Vector2(0.5f, 0.5f),
                    optionText,
                    defaultFont()
                ),
                this
            );
            optionButton.setActionCommand(optionText);
            optionButton.setLayer(getLayer());
            canvasGrid.addChild(optionButton);
        }

        sync_dropdownItem();
    }
    
    public void openDropdown() {
        open = true;
        sync_dropdownItem();
    }

    public void closeDropdown() {
        open = false;
        sync_dropdownItem();
    }

    public boolean isOpen() {
        return open;
    }

    public String getSelectedOption() {
        if (selected) {
            return selectedOption;
        }

        return null;
    }

    public void setSelectedOption(String selectedOption) {
        this.selectedOption = selectedOption;
        this.selected = true;

        sync_selectedOption();
    }

    @Override
    public Vector2 getSize() {
        return open ? new Vector2(size.x, size.y * (optionCount + 1)) : new Vector2(size);
    }

    @Override
    public void setLayer(int layer) {
        super.setLayer(layer);
        if (canvasButton != null) {
            canvasButton.setLayer(layer);
        }
        if (canvasGrid != null) {
            canvasGrid.setLayer(layer);
            for (CanvasObject option : canvasGrid.getChildren()) {
                option.setLayer(layer);
            }
        }
    }

    @Override
    public List<RenderJob> getRenderJobs(Transform parentTransform) {
        List<RenderJob> jobs = new ArrayList<>();
        layoutDropdown();

        if (canvasButton.isActive()) {
            jobs.addAll(canvasButton.getRenderJobs(new Transform()));
        }
        if (canvasGrid.isActive()) {
            jobs.addAll(canvasGrid.getRenderJobs(new Transform()));
        }
        return jobs;
    }

    public void sync_dropdownItem() {
        canvasButton.setActive(true);
        canvasGrid.setActive(open);
    }

    public void sync_selectedOption() {
        if (!selected) {
            return;
        }

        canvasButton.setText(selectedOption);
    }

    @Override
    public void mouseHoverEvent(CanvasButton button, MouseEvent e) {

    }

    @Override
    public void buttonDownEvent(CanvasButton button, MouseEvent e) {

    }

    @Override
    public void buttonPressEvent(CanvasButton button, MouseEvent e) {
        if (button == canvasButton) {
            if (open) {
                closeDropdown();
            } else {
                openDropdown();
            }
        } else {
            setSelectedOption(button.getActionCommand());
            closeDropdown();
            if (getActionListener() != null) {
                getActionListener().changed(this);
            }
        }
    }

    @Override
    public void buttonReleaseEvent(CanvasButton button, MouseEvent e) {
        
    }

    private void layoutDropdown() {
        Vector2 topLeft = getTopLeft();
        canvasButton.getTransform().setPosition(new Vector2(
            topLeft.x + size.x / 2.0,
            topLeft.y + size.y / 2.0
        ));
        canvasButton.setSize(size);

        canvasGrid.getTransform().setPosition(new Vector2(topLeft.x, topLeft.y + size.y));
        canvasGrid.setSize(new Vector2(size.x, size.y * Math.max(1, optionCount)));
        canvasGrid.applyLayout();
    }

    private CanvasTextFont defaultFont() {
        return new CanvasTextFont("Monospaced", Font.BOLD, 20, Color.WHITE);
    }
}
