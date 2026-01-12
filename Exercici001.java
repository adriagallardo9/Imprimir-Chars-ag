public class Exercici001 {

    public static void imprimir(char caracter, int cantitat) {
        for (int i = 0; i < cantitat; i++) {
            System.out.print(caracter);
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        imprimir('*', 5);
        imprimir('#', 3);
        imprimir('A', 4);
    }
}