import java.util.ArrayList;
import java.util.Collections;

public class Ucilica {

    ArrayList<Figura> figures = new ArrayList<>();

    public void addFigure(Figura figure){
        figures.add(figure);
    }

    public void pintAll(){
        for(Figura figure : figures){
            System.out.println(figure);
        }
    }

    public void sortBySurface(){
        Collections.sort(figures);
    }
}