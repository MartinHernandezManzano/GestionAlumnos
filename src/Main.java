import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        //declaraciones fundamentales
        boolean continuar = true;
        Scanner sc = new Scanner(System.in);
        ArrayList<Alumno> alumnos = new ArrayList<>();

        //leer archivo y llenar lista alumnos
        try (BufferedReader reader = new BufferedReader(new
                FileReader("alumnos.txt"))){
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
                //separamos por partes
                String[] partes = linea.split(";");
                String nombre = partes[0];
                String notasJuntas = partes[1];

                //separamos las notas
                String[] notasArray = notasJuntas.split(",");

                //guardamos las notas
                List<Double> notas = new ArrayList<>();
                for (String nota : notasArray) {
                    notas.add(Double.parseDouble(nota));
                }
                //creamos y guardamos al alumno
                Alumno alumno = new Alumno(nombre, notas);
                alumnos.add(alumno);
            }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo: " +
                    e.getMessage());
        }
        while (continuar) {
            System.out.println("---Introduce una opción---");
            System.out.println("1. Mostrar nota media de cada alumno");
            System.out.println("2. Mostrar listado de aprobados");
            System.out.println("3. Alumnos ordenados por media");
            System.out.println("4. Mostrar alumno con mejor media");
            System.out.println("5. Salir");
            int opcion = sc.nextInt();
            sc.nextLine();


            //opciones
            switch (opcion){
                case 1:
                    for (Alumno a  : alumnos) {
                        System.out.println(a.getNombre() + ": " + a.calcularMedia());
                    }
                    break;
                case 2:
                    System.out.println("Lista de aprobados: ");
                    for (Alumno a  : alumnos) {
                        if(a.estaAprobado()){
                            System.out.println(a.getNombre());
                        }
                    }
                    break;
                case 3:
                    alumnos.sort(Comparator.comparingDouble(Alumno::calcularMedia));
                    for(Alumno a : alumnos){
                        System.out.println(a.getNombre() + "- Media: " + a.calcularMedia());
                    }
                    break;
                case 4:
                    Alumno mejorAlumno = alumnos.getFirst();
                    double mejorMedia = mejorAlumno.calcularMedia();
                    for (Alumno a : alumnos) {
                        double mediaActual = a.calcularMedia();
                        if(mediaActual > mejorMedia){
                            mejorMedia = mediaActual;
                            mejorAlumno = a;
                        }
                    }
                    System.out.println("Mejor alumno: "  + mejorAlumno.getNombre() +
                            " - Media: " + mejorMedia);
                    break;
                case 5:
                    continuar = false;
                    break;
            }
        }
    }
}
