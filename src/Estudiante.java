public class Estudiante {

    private String nota1, nota2, nota3, nota4, nombre;

    public String getNota1() {
        return nota1;
    }

    public String getNota2() {
        return nota2;
    }

    public String getNota3() {
        return nota3;
    }

    public String getNota4() {
        return nota4;
    }

    public Estudiante(String nota1, String nota2,
                      String nota3, String nota4,
                      String nombre) {

        setNota1(nota1);
        setNota2(nota2);
        setNota3(nota3);
        setNota4(nota4);
        setNombre(nombre);
    }

    public void setNota1(String nota1) {

        try {

            double num1 = Double.parseDouble(nota1);

            if (num1 >= 0 && num1 <= 10) {
                this.nota1 = nota1;
            } else {
                System.out.println("La nota 1 debe estar entre 0 y 10");
            }

        } catch (NumberFormatException e) {

            System.out.println("Ingrese una nota 1 válida");
        }
    }

    public void setNota2(String nota2) {

        try {

            double num2 = Double.parseDouble(nota2);

            if (num2 >= 0 && num2 <= 10) {
                this.nota2 = nota2;
            } else {
                System.out.println("La nota 2 debe estar entre 0 y 10");
            }

        } catch (NumberFormatException e) {

            System.out.println("Ingrese una nota 2 válida");
        }
    }

    public void setNota3(String nota3) {

        try {

            double num3 = Double.parseDouble(nota3);

            if (num3 >= 0 && num3 <= 10) {
                this.nota3 = nota3;
            } else {
                System.out.println("La nota 3 debe estar entre 0 y 10");
            }

        } catch (NumberFormatException e) {

            System.out.println("Ingrese una nota 3 válida");
        }
    }

    public void setNota4(String nota4) {
        try {

            double num4 = Double.parseDouble(nota4);

            if (num4 >= 0 && num4 <= 10) {
                this.nota4 = nota4;
            } else {
                System.out.println("La nota 4 debe estar entre 0 y 10");
            }

        } catch (NumberFormatException e) {

            System.out.println("Ingrese una nota 4 válida");
        }
    }

    public void setNombre(String nombre) {

        if (nombre != null && !nombre.trim().isBlank()) {
            this.nombre = nombre;
        } else {
            System.out.println("Nombre inválido");
        }
    }

    public void datos(){

        System.out.println("Nombre: " + nombre);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Nota 3: " + nota3);
        System.out.println("Nota 4: " + nota4);
        System.out.println("Promedio: " + String.format("%.2f", promedio()));
        System.out.println("Promedio Entero: " + trans());

    }

    public double promedio(){
        try{
            double n1 = Double.parseDouble(nota1);
            double n2 = Double.parseDouble(nota2);
            double n3 = Double.parseDouble(nota3);
            double n4 = Double.parseDouble(nota4);

            double promedi = (n1 + n2 + n3 + n4) / 4;
            return promedi;

        } catch (NullPointerException e){
            System.out.println("Cálculo inválido, ingresa valores numéricos!");
            return 0;

        }
    }

    public int trans(){

        int prom = (int)promedio();

        return prom;
    }



}