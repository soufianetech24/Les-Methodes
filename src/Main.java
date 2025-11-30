import java.util.Scanner;

public class Main {

    public static void Saluer(){

        System.out.println(" bonjours  ");
    }
    public static void Presnter()
    {
        System.out.println(" je m'apelle soufiane ");
    }
    // Methodes avec deux parametre Adittioner

     public static void Additioner(int n1 , int n2){
        int somme = n1 + n2 ;
        System.out.println("la somme de "+n1+" et "+n2+" est :" +somme);
        System.out.println("======== Multiplication =======");
     }

    // Methodes avec deux parametre Avec input
      static int x, y ;
     public static void Multiplication(int x , int y){
         Scanner sc = new Scanner(System.in);
         System.out.println(" entrer la valeur de deux nombre : ");
          x = sc.nextInt();
          y = sc.nextInt();
         int somme = x * y ;
         System.out.println(" la mutltiplication de "+x+ " * "+y+" est :" +somme );
         System.out.println("===== Methode qui return moyenne ======");
     }

    // void ne return rien

    static double a , b ,c , moyenne ;
    public static double CalculerMoyenne(){
         Scanner sc = new Scanner(System.in);
         System.out.println(" entrer la note de trois nombre : ");
         a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();
        moyenne = (a + b + c)/3;
        return moyenne ;

    }
    public static void affichermoyenne(){
        System.out.println(" la moyenne est " + moyenne);
    }

     public static void main(String[] args) {

        Saluer();
        Presnter();
        Additioner(2,4);
        Multiplication(x ,y);
        CalculerMoyenne();
        affichermoyenne();

     }
}


