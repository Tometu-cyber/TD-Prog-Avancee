package miage.TDAnnotations;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class EtatsSynthetiques {

    public static void afficheChampsSeance3(Class<?> cl) {
        System.out.println("Champs de " + cl.getName() + " (séance 1) :");

        Field[] champs = null;
        champs = cl.getDeclaredFields();

        for (Field f : champs) {
            InfosGen info = f.getAnnotation(InfosGen.class);

            if (info != null && info.seance() == 1) {
                String modificateurs = Modifier.toString(f.getModifiers());
                String type = f.getType().getSimpleName();
                String nom = f.getName();
                System.out.println(modificateurs + " " + type + " " + nom + ";");
            }
        }
    }

    public static void main(String[] args) {
        afficheChampsSeance3(Calculatrice.class);
    }
}
