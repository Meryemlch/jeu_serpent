class NourritureFactory {
    public static Nourriture creerNourriture(int maxX, int maxY) {
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        return new NourritureNormale(x, y);
    }
}