package Evaluacion_2;

public class Ejercicio8 {
	public static void main(String[] args) {
		Estudiante est = new Estudiante("Andres", 20, "Ingenieria");
		est.presentarse();
	}

}
class Usuario {
String nombre;
int edad;

public Usuario(String nombre, int edad) {
this.nombre = nombre;
this.edad = edad;
}
public void presentarse() {
System.out.println("Hola, soy " + nombre + " y tengo " + edad + " años.");
 }
}
class Estudiante extends Usuario {
String carrera;

public Estudiante(String nombre,int edad, String carrera) {
super(nombre, edad);
this.carrera = carrera;
}
// Puedes sobreescribir métodos si lo deseas
}
