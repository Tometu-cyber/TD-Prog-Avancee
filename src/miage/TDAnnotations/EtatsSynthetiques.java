package miage.TDAnnotations;

import miage.TDIntrospection.AnalyseurDeClasse;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class EtatsSynthetiques {

    // 3.1.A : contenu des annotations d'une classe et de ses membres
    public static void afficheAnnotations(Class<?> cl) {
        System.out.println("Classe " + cl.getName());
        afficheElement("classe " + cl.getSimpleName(), cl);

        for (Field f : cl.getDeclaredFields()) {
            afficheElement("champ " + f.getName(), f);
        }
        for (Constructor<?> c : cl.getDeclaredConstructors()) {
            afficheElement("constructeur " + cl.getSimpleName(), c);
        }
        for (Method m : cl.getDeclaredMethods()) {
            afficheElement("méthode " + m.getName(), m);
        }
    }

    private static void afficheElement(String libelle, AnnotatedElement element) {
        Annotation[] annotations = element.getDeclaredAnnotations();
        if (annotations.length == 0) {
            return;
        }
        System.out.println("  " + libelle);
        for (Annotation a : annotations) {
            System.out.println("    " + a);
        }
    }

    // 3.1.B : champs créés lors de la séance 3, avec leur signature
    public static void afficheChampsSeance3(Class<?> cl) {
        System.out.println("Champs de " + cl.getName() + " (séance 3) :");

        Field[] champs = null;
        champs = cl.getDeclaredFields();

        for (Field f : champs) {
            InfosGen info = f.getAnnotation(InfosGen.class);

            if (info != null && info.seance() == 3) {
                String modificateurs = Modifier.toString(f.getModifiers());
                String type = f.getType().getSimpleName();
                String nom = f.getName();
                System.out.println(modificateurs + " " + type + " " + nom + ";");
            }
        }
    }

    public static void main(String[] args) {
        afficheAnnotations(Calculatrice.class);
        afficheAnnotations(AnalyseurDeClasse.class);
        afficheChampsSeance3(Calculatrice.class);
    }
}
