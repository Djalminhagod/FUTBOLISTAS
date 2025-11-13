package FUTBOLISTAS;

import java.util.Scanner;

public class ejercicio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] jugadores = {
                {"Jude Bellingham", "21", "Centrocampista", "Real Madrid"},
                {"Vini Jr", "24", "Delantero", "Real Madrid"},
                {"Federico Valverde", "26", "Centrocampista", "Real Madrid"},
                {"Antonio Rüdiger", "31", "Defensa", "Real Madrid"},
                {"Thibaut Courtois", "32", "Portero", "Real Madrid"},
                {"Luka Modric", "39", "Centrocampista", "Real Madrid"},
                {"Dani Carvajal", "32", "Defensa", "Real Madrid"},
                {"Eduardo Camavinga", "22", "Centrocampista", "Real Madrid"},
                {"Lamine Yamal", "18", "Delantero", "FC Barcelona"},
                {"Gavi", "20", "Centrocampista", "FC Barcelona"},
                {"Pedri", "22", "Centrocampista", "FC Barcelona"},
                {"Robert Lewandowski", "36", "Delantero", "FC Barcelona"},
                {"Jules Koundé", "26", "Defensa", "FC Barcelona"},
                {"Marc-André ter Stegen", "32", "Portero", "FC Barcelona"},
                {"Ronald Araújo", "25", "Defensa", "FC Barcelona"},
                {"Frenkie de Jong", "27", "Centrocampista", "FC Barcelona"},
                {"Jesús Navas", "38", "Defensa", "FC Sevilla"},
                {"Youssef En-Nesyri", "27", "Delantero", "FC Sevilla"},
                {"Lucas Ocampos", "30", "Delantero", "FC Sevilla"},
                {"Marcos Acuña", "33", "Defensa", "FC Sevilla"},
                {"Nemanja Gudelj", "32", "Centrocampista", "FC Sevilla"},
                {"Dodi Lukebakio", "27", "Delantero", "FC Sevilla"},
                {"Ørjan Nyland", "34", "Portero", "FC Sevilla"},
                {"Sergio Ramos", "38", "Defensa", "FC Sevilla"},
                {"Nico Williams", "22", "Delantero", "Athletic de Bilbao"},
                {"Iñaki Williams", "30", "Delantero", "Athletic de Bilbao"},
                {"Oihan Sancet", "24", "Centrocampista", "Athletic de Bilbao"},
                {"Unai Simón", "27", "Portero", "Athletic de Bilbao"},
                {"Daniel Vivian", "25", "Defensa", "Athletic de Bilbao"},
                {"Óscar de Marcos", "35", "Defensa", "Athletic de Bilbao"},
                {"Ander Herrera", "35", "Centrocampista", "Athletic de Bilbao"},
                {"Gorka Guruzeta", "28", "Delantero", "Athletic de Bilbao"},
                {"Lucas Pérez", "36", "Delantero", "RCD Deportivo"},
                {"Yeremay Hernández", "22", "Centrocampista", "RCD Deportivo"},
                {"Diego Villares", "28", "Centrocampista", "RCD Deportivo"},
                {"Pablo Martínez", "35", "Defensa", "RCD Deportivo"},
                {"Germán Parreño", "38", "Portero", "RCD Deportivo"},
                {"David Mella", "19", "Delantero", "RCD Deportivo"},
                {"Miguel Loureiro", "28", "Defensa", "RCD Deportivo"},
                {"Mario Soriano", "27", "Centrocampista", "RCD Deportivo"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},
                {"L","L","L","L"},

        };
        boolean bandera = false;
        while (bandera != true) {
            System.out.println("Elige una opcion (ej a,b,c,d,e,f)");
            System.out.println(
                    "        a. Ingresar jugador.\n" +
                    "        b. Buscar jugadores de equipo.\n" +
                    "        c. Buscar jugador.\n" +
                    "        d. Eliminar jugador.\n" +
                    "        e. Ver información.\n" +
                    "        f. Salir");
            String opcion = sc.next();
            switch (opcion) {
                case "a":
                    for (int i = 0; i < jugadores.length; i++) {
                        if (jugadores[i][0].equals("L")) {
                            System.out.println("libres "+i);
                        }
                    }
                        int posi = sc.nextInt();
                        String nada = sc.nextLine();
                        System.out.println("di nombre jugador");
                        String nombren = sc.nextLine();
                        jugadores[posi][0] = nombren;
                        System.out.println("edad jugador");
                        String edad = sc.nextLine();
                        jugadores[posi][1] = edad;
                        System.out.println("Posicion jugador");
                        String posicionnueva = sc.nextLine();
                        jugadores[posi][2] = posicionnueva;
                        System.out.println("equipo jugador");
                        String equiponew = sc.nextLine();
                        jugadores[posi][3] = equiponew;


                    break;

                case "b":
                    System.out.println("que equipo quiere buscar ");
                    nada = sc.nextLine();
                    String equipo = sc.nextLine();
                    for (int i = 0; i < jugadores.length; i++) {
                        if (equipo.equalsIgnoreCase(jugadores[i][3])) {
                            System.out.println("Estos son los jugadores "+jugadores[i][0]);

                        }

                    }
                    break;
                case "c":
                    System.out.println("que jugador quiere buscar ");
                    String nombre = sc.nextLine();
                    for (int i = 0; i < jugadores.length; i++) {
                        if (nombre.equalsIgnoreCase(jugadores[i][0])) {
                            for (int j = 0; j < jugadores[i].length; j++) {
                                System.out.print(jugadores[i][j]);
                            }

                        }

                    }
                    break;
                case "d":
                    System.out.println("que jugador quieres eliminar");
                    int eliminar = sc.nextInt();
                    for (int i = 0; i < jugadores.length; i++){
                        if (eliminar==i) {
                            for (int j = 0; j < jugadores[i].length; j++) {
                                jugadores[i][j] = "L";
                                System.out.println(jugadores[i][j]);
                            }
                        }
                    }
                    break;
                case "e":
                    for (int i = 0; i < jugadores.length; i++) {
                        System.out.println("nombre "+jugadores[i][0]+" posicion "+i);
                    }
                    break;
                    case "f":
                        bandera = true;
                        break;

                        default:
                            System.out.println("opcion incorrecta");
                            break;
            }
        }





    }
}
