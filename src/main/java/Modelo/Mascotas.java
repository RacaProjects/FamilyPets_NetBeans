package Modelo;

public class Mascotas {
    private int id;
    private String nombre;
    private int edad;
    private String genero;

    // Constructor vacío
    public Mascotas() {}

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getGenero() { return genero; }
    public void setGenero(String tipo) { this.genero = tipo; }
}
