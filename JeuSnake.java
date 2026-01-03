import java.util.List;

public class JeuSnake {
    private static JeuSnake instance;
    private Serpent serpent;
    private Nourriture nourriture;
    private int score;
    private boolean enCours;
    private Direction direction;
    private boolean pause;
    private static final int VITESSE = 150;
    private static final int TAILLE_GRILLE = 20;
    
    private JeuSnake() {
        initialiserJeu();
    }
    
    public static JeuSnake getInstance() {
        if (instance == null) {
            instance = new JeuSnake();
        }
        return instance;
    }
    
    private void initialiserJeu() {
        this.serpent = new Serpent();
        this.nourriture = NourritureFactory.creerNourriture(TAILLE_GRILLE, TAILLE_GRILLE);
        this.score = 0;
        this.enCours = true;
        this.direction = Direction.DROITE;
        this.pause = false;
    }
    
    public void mettreAJour() {
        if (pause || !enCours) return;
        
        serpent.setDirection(direction);
        serpent.bouger();
        
        if (serpent.getTete().equals(nourriture.getPosition())) {
            score++;
            serpent.grandir();
            nourriture = NourritureFactory.creerNourriture(TAILLE_GRILLE, TAILLE_GRILLE);
        }
        
        verifierCollisions();
    }
    
    private void verifierCollisions() {
        Position tete = serpent.getTete();
        
        if (tete.getX() < 0 || tete.getX() >= TAILLE_GRILLE || 
            tete.getY() < 0 || tete.getY() >= TAILLE_GRILLE) {
            enCours = false;
        }
        
        List<Position> corps = serpent.getCorps();
        for (int i = 1; i < corps.size(); i++) {
            if (tete.equals(corps.get(i))) {
                enCours = false;
                break;
            }
        }
    }
    
    public void changerDirection(Direction nouvelleDirection) {
        if ((direction == Direction.HAUT && nouvelleDirection != Direction.BAS) ||
            (direction == Direction.BAS && nouvelleDirection != Direction.HAUT) ||
            (direction == Direction.GAUCHE && nouvelleDirection != Direction.DROITE) ||
            (direction == Direction.DROITE && nouvelleDirection != Direction.GAUCHE)) {
            this.direction = nouvelleDirection;
        }
    }
    
    public void mettreEnPause() {
        this.pause = !this.pause;
    }
    
    public void redemarrer() {
        initialiserJeu();
    }
    
    
    public Serpent getSerpent() { return serpent; }
    public Nourriture getNourriture() { return nourriture; }
    public int getScore() { return score; }
    public boolean estEnCours() { return enCours; }
    public boolean estEnPause() { return pause; }
    public int getTailleGrille() { return TAILLE_GRILLE; }
}
