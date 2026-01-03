import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FenetreJeu extends JFrame implements ObservateurJeu {
    private JeuController controller;
    private PanelJeu panelJeu;
    private JLabel labelScore;
    private Timer timerJeu;
    
    public FenetreJeu() {
        controller = new JeuController();
        
        setTitle("🐍 SNAKE GAME 🍎");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        initialiserUI();
        initialiserControles();
        demarrerTimer();
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void initialiserUI() {
        JPanel panelInfo = new JPanel(new GridLayout(1, 2));
        panelInfo.setBackground(new Color(50, 50, 50));
        
        labelScore = new JLabel("Score: 0", SwingConstants.CENTER);
        labelScore.setFont(new Font("Arial", Font.BOLD, 18));
        labelScore.setForeground(Color.GREEN);
        
        JLabel labelControles = new JLabel("Contrôles: ZQSD / FLÈCHES", SwingConstants.CENTER);
        labelControles.setFont(new Font("Arial", Font.PLAIN, 14));
        labelControles.setForeground(Color.CYAN);
        
        panelInfo.add(labelScore);
        panelInfo.add(labelControles);
        add(panelInfo, BorderLayout.NORTH);
        
        panelJeu = new PanelJeu(controller);
        add(panelJeu, BorderLayout.CENTER);
        
        JPanel panelBoutons = new JPanel();
        panelBoutons.setBackground(Color.DARK_GRAY);
        
        JButton btnPause = creerBouton("⏸️ Pause", e -> {
            controller.mettreEnPause();
            timerJeu.stop();
            if (!controller.getJeu().estEnPause()) {
                timerJeu.start();
            }
        });
        
        JButton btnRedemarrer = creerBouton("🔄 Redémarrer", e -> {
            controller.redemarrer();
            if (!timerJeu.isRunning()) {
                timerJeu.start();
            }
        });
        
        panelBoutons.add(btnPause);
        panelBoutons.add(btnRedemarrer);
        add(panelBoutons, BorderLayout.SOUTH);
    }
    
    private JButton creerBouton(String texte, ActionListener action) {
        JButton btn = new JButton(texte);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.addActionListener(action);
        return btn;
    }
    
    private void initialiserControles() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_Z:
                    case KeyEvent.VK_UP: controller.changerDirection(Direction.HAUT); break;
                    case KeyEvent.VK_S:
                    case KeyEvent.VK_DOWN: controller.changerDirection(Direction.BAS); break;
                    case KeyEvent.VK_Q:
                    case KeyEvent.VK_LEFT: controller.changerDirection(Direction.GAUCHE); break;
                    case KeyEvent.VK_D:
                    case KeyEvent.VK_RIGHT: controller.changerDirection(Direction.DROITE); break;
                    case KeyEvent.VK_SPACE: 
                        controller.mettreEnPause();
                        if (controller.getJeu().estEnPause()) {
                            timerJeu.stop();
                        } else {
                            timerJeu.start();
                        }
                        break;
                    case KeyEvent.VK_R: 
                        controller.redemarrer();
                        timerJeu.start();
                        break;
                }
            }
        });
        setFocusable(true);
        requestFocus();
    }
    
    private void demarrerTimer() {
        timerJeu = new Timer(150, e -> {
            JeuSnake jeu = controller.getJeu();
            jeu.mettreAJour();
            labelScore.setText("Score: " + jeu.getScore());
            panelJeu.repaint();
            
            if (!jeu.estEnCours()) {
                timerJeu.stop();
                int choix = JOptionPane.showConfirmDialog(this,
                    "🎮 GAME OVER ! 🎮\nScore final: " + jeu.getScore() + 
                    "\n\nVoulez-vous rejouer?",
                    "Partie terminée",
                    JOptionPane.YES_NO_OPTION);
                
                if (choix == JOptionPane.YES_OPTION) {
                    controller.redemarrer();
                    timerJeu.start();
                }
            }
        });
        timerJeu.start();
    }
    
    @Override
    public void mettreAJour(String evenement) {
        System.out.println("[JEU] " + evenement);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(FenetreJeu::new);
    }
}