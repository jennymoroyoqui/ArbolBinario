package arbolbinario;

import java.util.Objects;

public class Familiar {
  private String nombre;
    private int edad;
    private String ocupacion;
    private boolean fallecio;
    private String lugarNacimiento;

    public Familiar(String nombre, int edad, String ocupacion, boolean fallecio, String lugarNacimiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.ocupacion = ocupacion;
        this.fallecio = fallecio;
        this.lugarNacimiento = lugarNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años) - " + ocupacion + " - " +
                (fallecio ? "Fallecio" : "Vivo") + " - Nacio en " + lugarNacimiento;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Familiar))
            return false;
        Familiar otro = (Familiar) obj;
        return nombre.equalsIgnoreCase(otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase());
    }
}