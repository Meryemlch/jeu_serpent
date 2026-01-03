class NourritureNormale implements Nourriture {
    private Position position;
    private static final int VALEUR = 1;
    
    public NourritureNormale(int x, int y) {
        this.position = new Position(x, y);
    }
    
    @Override
    public Position getPosition() {
        return position;
    }
    
    @Override
    public int getValeur() {
        return VALEUR;
    }
}