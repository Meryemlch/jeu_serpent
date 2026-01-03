class JeuController {
    private JeuSnake jeu;
    
    public JeuController() {
        this.jeu = JeuSnake.getInstance();
    }
    
    public void demarrerJeu() {
        jeu.redemarrer();
    }
    
    public void changerDirection(Direction direction) {
        jeu.changerDirection(direction);
    }
    
    public void mettreEnPause() {
        jeu.mettreEnPause();
    }
    
    public void redemarrer() {
        jeu.redemarrer();
    }
    
    public JeuSnake getJeu() {
        return jeu;
    }
}
