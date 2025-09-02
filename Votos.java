import java.util.Scanner;
class Votos{
    public static void main(String[] args){
        Scanner op=new Scanner(System.in);

        String[] pelicula = new String[10];
        pelicula[0] = "Cars";
        pelicula[1] = "Ultraman";
        pelicula[2] = "Scarface";
        pelicula[3] = "minion";
        pelicula[4] = "mai lirol poni";
        pelicula[5] = "simpson";
        pelicula[6] = "foxy";
        pelicula[7] = "la vida es bella";
        pelicula[8] = "spiderman";
        pelicula[9] = "tomas tren";
        int [][] datos;
        int cant;
        int puntuacion;
        int carnet;

        System.out.println("Identifiquese con su carnet");
        carnet = op.nextInt();

        System.out.println("cuantas personas calificaran esta vez");
        cant = op.nextInt();

        datos = new int [cant][10];

        for (int i = 0; i < cant; i++){
            System.out.println("Critico " + (i + 1));
            for (int j = 0; j<10; j++){
                System.out.println("ingrese la puntuacion para la pelicula: " + pelicula [j]);
                puntuacion = op.nextInt();
                datos [i][j] = puntuacion;

            }
        }

    }
}