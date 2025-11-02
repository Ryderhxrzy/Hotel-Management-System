package customButtons;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

public class button extends JButton {
    
    public button () {        
        
        
        
        setColor(new Color(68, 55, 54));
        colorOver = new Color (68, 55, 54); 
        colorClick = new Color (68, 55, 54);
        setContentAreaFilled(false);
        setBorderPainted(false);
             
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(getColorOver());
                over = true;
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }            
            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(getColor());
                over = false;
                setCursor(Cursor.getDefaultCursor());
            }
            @Override
            public void mousePressed(MouseEvent e) {
                setBackground(getColorClick());
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                if(over) {
                    setBackground(getColorOver());
                }
                else {
                    setBackground(getColor());
                }
            }                                
        });
    }

    public boolean isOver() {
        return over;
    }

    public void setOver(boolean over) {
        this.over = over;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Color getColorOver() {
        return colorOver;
    }

    public void setColorOver(Color colorOver) {
        this.colorOver = colorOver;
    }

    public Color getColorClick() {
        return colorClick;
    }

    public void setColorClick(Color colorClick) {
        this.colorClick = colorClick;
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
    
    private boolean over;
    private Color color;
    private Color colorOver;
    private Color colorClick;
    private Color borderColor;
    private int radius = 0;  

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D)g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(borderColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        g2.setColor(getBackground());
        
        g2.fillRoundRect(2, 2, getWidth() -2, getHeight() -2, radius, radius);
        super.paintComponent(g);  
    }   
}
