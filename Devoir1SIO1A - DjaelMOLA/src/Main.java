import java.text.DecimalFormat;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.###");
        int choix = 0;
        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("3 : Exercice 3");
                System.out.println("4 : Exercice 4");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();
            }while(choix < 0 || choix > 4);

            switch(choix)
            {
                case 1 :
                    int nbKm;
                    float volm;
                    int poids;
                    int frais = 50;
                    do {
                        System.out.print("Nombre de Kms : ");
                        nbKm = input.nextInt();
                    }while (nbKm < 0 );
                    do {
                        System.out.print("Volume en m3 : ");
                        volm = input.nextFloat();
                    }while (volm < 0 );
                    do {
                        System.out.print("Poids : ");
                        poids = input.nextInt();
                    }while (poids < 0 );
                    if(nbKm > 100)
                    {
                        nbKm = nbKm - 100;
                        nbKm = nbKm * 1/2;
                        frais = frais + nbKm;
                    }
                    else
                    {
                        frais = frais + 0;
                    }
                    if(volm >= 1)
                    {
                        frais = frais + 20;
                    }
                    else
                    {
                        frais = frais + 0;
                    }
                    if(poids < 60)
                    {
                        poids = poids - 60;
                        frais = frais + poids;
                    }
                    else
                    {
                        frais = frais + 0;
                    }
                    System.out.println("Vos frais de port sont de : " + frais);
                    break;
                case 2 :
                    // A vous de jouer
                    break;
                case 3 :
                    int nombre1;
                    int nombre2;
                    int nombre3;
                    double mise = 50;
                    double solde;
                    solde = 50;
                    nombre1 = input.nextInt();
                    nombre2 = input.nextInt();
                    nombre3 = input.nextInt();
                    System.out.print("Vous avez tiré les nombres " + nombre1 + " " + nombre2 + " " + nombre3);
                    do {
                        System.out.println("Vous avez tiré les nombres " + nombre1 + " " + nombre2 + " " + nombre3);
                        System.out.println("Combien voulez vous miser : ");
                        solde = input.nextInt();
                    }while (solde < 0 );
                    if(mise < solde)
                    {
                        System.out.print("Veuillez choisir une mise inférieure au solde ");

                    }
                    else{
                        // appeler la fonction que je n'ai donc pas créé précedemment qui lance les jeux 
                        // remonter dans la boucle à la ligne 90 si on gagne 
                        // si on perds,     solde = 0;
                    }
                    break;
                case 4 :
                    int nbLignes;
                    int nbColonnes;
                    String ligne = "";
                    do {
                        System.out.print("Nombre de lignes : ");
                        nbLignes = input.nextInt();
                        System.out.print("Nombre de lignes : ");
                        nbColonnes = input.nextInt();
                    }while(nbLignes < 0);
                    {
                        ligne = ligne + nbLignes + " ";
                        nbColonnes = nbColonnes - 1;
                    }
                    System.out.println(ligne);
                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}