import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args){

        Ucilica ucilica = new Ucilica();
        ucilica.addFigure(new Krug(4));
        ucilica.addFigure(new Krug(12));
        ucilica.addFigure(new Trokut(4,5,7));
        ucilica.addFigure(new Trokut(6,8,10));
        ucilica.addFigure(new Pravokutnik(4,5));
        ucilica.addFigure(new Pravokutnik(7,10));

        System.out.println("Figures before sorting: ");
        ucilica.pintAll();

        ucilica.sortBySurface();

        System.out.println("Figures sorted by surface: ");
        ucilica.pintAll();
    }
}