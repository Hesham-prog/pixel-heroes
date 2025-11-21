package com.game.mario;

import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;
import javafx.scene.text.TextAlignment;

public class CustomButton {
    private double x, y, width, height;
    private String text;
    private Color bgColor, hoverColor, textColor;
    private boolean hovered = false;
    private boolean enabled = true;
    private Runnable onClick;
    
    public CustomButton(double x, double y, double width, double height, String text) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.text = text;
        this.bgColor = Color.rgb(70, 130, 220);
        this.hoverColor = Color.rgb(90, 150, 240);
        this.textColor = Color.WHITE;
    }
    
    public CustomButton(double x, double y, double width, double height, String text, Color bgColor) {
        this(x, y, width, height, text);
        this.bgColor = bgColor;
        this.hoverColor = bgColor.brighter();
    }
    
    public void setOnClick(Runnable action) {
        this.onClick = action;
    }
    
    public void setHovered(boolean hovered) {
        this.hovered = hovered;
    }
    
    public boolean contains(double mouseX, double mouseY) {
        return enabled && mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
    
    public void checkHover(double mouseX, double mouseY) {
        hovered = contains(mouseX, mouseY);
    }
    
    public void handleClick(double mouseX, double mouseY) {
        if (enabled && hovered && onClick != null) {
            onClick.run();
        }
    }
    
    public void draw(GraphicsContext gc) {
        Color currentColor = hovered ? hoverColor : bgColor;
        
        if (!enabled) {
            currentColor = Color.rgb(100, 100, 100);
        }
        
        gc.setFill(Color.rgb(0, 0, 0, 0.4));
        gc.fillRoundRect(x + 4, y + 4, width, height, 15, 15);
        
        LinearGradient gradient = new LinearGradient(0, y, 0, y + height, false, CycleMethod.NO_CYCLE,
            new Stop(0, currentColor.brighter()),
            new Stop(1, currentColor.darker())
        );
        gc.setFill(gradient);
        gc.fillRoundRect(x, y, width, height, 15, 15);
        
        gc.setStroke(currentColor.brighter().brighter());
        gc.setLineWidth(hovered ? 3 : 2);
        gc.strokeRoundRect(x, y, width, height, 15, 15);
        
        gc.setFill(textColor);
        gc.setFont(GameFonts.bold(18));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        gc.fillText(text, x + width / 2, y + height / 2);
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    
    public boolean isHovered() {
        return hovered;
    }
}
