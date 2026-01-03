import javax.swing.*;
import java.awt.*;
import java.util.List;

class PanelJeu extends JPanel {
    private JeuController controller;
    
    public PanelJeu(JeuController controller) {
        this.controller = controller;
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(600, 600));
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                            RenderingHints.VALUE_ANTIALIAS_ON);
        
        JeuSnake jeu = controller.getJeu();
        int tailleCellule = Math.min(getWidth(), getHeight()) / jeu.getTailleGrille();
        
        dessinerNourriture(g2d, jeu, tailleCellule);
        dessinerSerpent(g2d, jeu, tailleCellule);
        dessinerGrille(g2d, jeu, tailleCellule);
    }
    
    private void dessinerGrille(Graphics2D g2d, JeuSnake jeu, int tailleCellule) {
        g2d.setColor(new Color(30, 30, 30));
        
        for (int x = 0; x <= jeu.getTailleGrille(); x++) {
            int xPos = x * tailleCellule;
            g2d.drawLine(xPos, 0, xPos, jeu.getTailleGrille() * tailleCellule);
        }
        
        for (int y = 0; y <= jeu.getTailleGrille(); y++) {
            int yPos = y * tailleCellule;
            g2d.drawLine(0, yPos, jeu.getTailleGrille() * tailleCellule, yPos);
        }
    }
    
    private void dessinerNourriture(Graphics2D g2d, JeuSnake jeu, int tailleCellule) {
        Position pos = jeu.getNourriture().getPosition();
        int x = pos.getX() * tailleCellule;
        int y = pos.getY() * tailleCellule;
        
        GradientPaint gradient = new GradientPaint(
            x, y, new Color(255, 50, 50),
            x + tailleCellule, y + tailleCellule, new Color(200, 0, 0)
        );
        g2d.setPaint(gradient);
        g2d.fillOval(x + 2, y + 2, tailleCellule - 4, tailleCellule - 4);
    }
    
    private void dessinerSerpent(Graphics2D g2d, JeuSnake jeu, int tailleCellule) {
        List<Position> corps = jeu.getSerpent().getCorps();
        
        for (int i = 0; i < corps.size(); i++) {
            Position segment = corps.get(i);
            int x = segment.getX() * tailleCellule;
            int y = segment.getY() * tailleCellule;
            
            if (i == 0) {
                g2d.setColor(new Color(0, 200, 0));
                g2d.fillRoundRect(x + 1, y + 1, tailleCellule - 2, tailleCellule - 2, 15, 15);
                
                g2d.setColor(Color.WHITE);
                g2d.fillOval(x + 7, y + 7, tailleCellule/4, tailleCellule/4);
                g2d.fillOval(x + tailleCellule - 7 - tailleCellule/4, y + 7, 
                            tailleCellule/4, tailleCellule/4);
            } else {
                float progression = 1.0f - (float)i / corps.size();
                Color couleur = new Color(0, (int)(100 + 100 * progression), 0);
                g2d.setColor(couleur);
                g2d.fillRoundRect(x + 2, y + 2, tailleCellule - 4, tailleCellule - 4, 8, 8);
            }
        }
    }
}
