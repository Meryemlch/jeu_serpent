import java.util.LinkedList;
import java.util.List;

public class Serpent {
    private LinkedList<Position> corps;
    private Direction direction;
    private boolean doitGrandir;
    
    public Serpent() {
        this.corps = new LinkedList<>();
        corps.add(new Position(10, 10));
        corps.add(new Position(9, 10));
        corps.add(new Position(8, 10));
        this.direction = Direction.DROITE;
        this.doitGrandir = false;
    }
    
    public void bouger() {
        Position tete = getTete();
        Position nouvelleTete = null;
        
        switch (direction) {
            case HAUT: nouvelleTete = new Position(tete.getX(), tete.getY() - 1); break;
            case BAS: nouvelleTete = new Position(tete.getX(), tete.getY() + 1); break;
            case GAUCHE: nouvelleTete = new Position(tete.getX() - 1, tete.getY()); break;
            case DROITE: nouvelleTete = new Position(tete.getX() + 1, tete.getY()); break;
        }
        
        corps.addFirst(nouvelleTete);
        
        if (!doitGrandir) {
            corps.removeLast();
        } else {
            doitGrandir = false;
        }
    }
    
    public void grandir() {
        this.doitGrandir = true;
    }
    
    public Position getTete() {
        return corps.getFirst();
    }
    
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    public List<Position> getCorps() {
        return new LinkedList<>(corps);
    }
    
    public int getLongueur() {
        return corps.size();
    }
}