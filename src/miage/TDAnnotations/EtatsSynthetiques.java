package miage.TDAnnotations;

import miage.TDIntrospection.AnalyseurDeClasse;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.stream.Collectors;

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

    // 3.1.C : méthodes non finalisées créées lors de la séance 3
    public static void afficheMethodesNonFinaliseesSeance3(Class<?> cl) {
        System.out.println("Méthodes non finalisées de " + cl.getName() + " (séance 3) :");

        for (Method m : cl.getDeclaredMethods()) {
            InfosGen gen = m.getAnnotation(InfosGen.class);
            InfosDev dev = m.getAnnotation(InfosDev.class);

            if (gen != null && gen.seance() == 3 && dev != null && dev.completude() != InfosDev.Completude.FINALISEE) {
                String parametres = Arrays.stream(m.getParameterTypes())
                        .map(Class::getSimpleName)
                        .collect(Collectors.joining(", "));
                System.out.println(Modifier.toString(m.getModifiers()) + " "
                        + m.getReturnType().getSimpleName() + " "
                        + m.getName() + "(" + parametres + ");");
            }
        }
    }

    // 3.2 : exécution des méthodes sous condition
    public static void executeMethodesFinalisees(Class<?> cl) {
        System.out.println("Exécution sur " + cl.getName() + " :");
        try {
            Constructor<?> constructeur = cl.getDeclaredConstructor();
            if (!estFinalise(constructeur)) {
                return;
            }
            Object instance = constructeur.newInstance();

            for (Method m : cl.getDeclaredMethods()) {
                Class<?>[] types = m.getParameterTypes();
                boolean queDesDouble = types.length > 0 && Arrays.stream(types)
                        .allMatch(t -> t == double.class || t == Double.class);

                if (estFinalise(m) && queDesDouble) {
                    Object[] arguments = new Object[types.length];
                    for (int i = 0; i < arguments.length; i++) {
                        arguments[i] = (double) (i + 1);
                    }
                    System.out.println(m.getName() + Arrays.toString(arguments));
                    m.invoke(instance, arguments);
                }
            }
        } catch (NoSuchMethodException e) {
            System.out.println("Pas de constructeur sans paramètre");
        } catch (ReflectiveOperationException e) {
            System.out.println("Erreur à l'exécution : " + e);
        }
    }

    private static boolean estFinalise(AnnotatedElement element) {
        InfosDev dev = element.getAnnotation(InfosDev.class);
        return dev != null && dev.completude() == InfosDev.Completude.FINALISEE;
    }

    public static void main(String[] args) {
        afficheAnnotations(Calculatrice.class);
        afficheAnnotations(AnalyseurDeClasse.class);
        afficheChampsSeance3(Calculatrice.class);
        afficheMethodesNonFinaliseesSeance3(Calculatrice.class);
        executeMethodesFinalisees(Calculatrice.class);
    }
}
