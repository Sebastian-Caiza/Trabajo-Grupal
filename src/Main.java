import java.util.Scanner;

public class Main{
    public static void main(String[] argvs){

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la primera nota: ");
        String nota1 = sc.nextLine();
        System.out.print("Ingrese la segunda nota: ");
        String nota2 = sc.nextLine();
        System.out.print("Ingrese la tercera nota: ");
        String nota3 = sc.nextLine();
        System.out.print("Ingrese la cuarta nota: ");
        String nota4 = sc.nextLine();
        System.out.println("Ingrese el nombre");
        String nombre = sc.nextLine();

        Estudiante e1 = new Estudiante(nota1,nota2, nota3, nota4, nombre);


        e1.datos();

    }
}