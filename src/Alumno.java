import java.util.*;

public class Alumno {
    private String nombre;
    private List<Double> notas;

    //constructor
    public Alumno(String nombre, List<Double> notas) {
        this.nombre = nombre;
        this.notas = notas;
    }
    //metodos del alumno
    public double calcularMedia(){
        double suma = 0;
        for(Double nota: notas){
            suma += nota;
        }
        return suma/notas.size();
    }

    public boolean estaAprobado(){
        return calcularMedia()>= 5.0;
    }

    //getters, setters y demas
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Double> getNotas() {
        return notas;
    }

    public void setNotas(List<Double> notas) {
        this.notas = notas;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Alumno alumno = (Alumno) o;
        return Objects.equals(nombre, alumno.nombre) && Objects.equals(notas, alumno.notas);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, notas);
    }
}