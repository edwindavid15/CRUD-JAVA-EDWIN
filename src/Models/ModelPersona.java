/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;
import java.util.Date;
public class ModelPersona {
    private int id;
    private String nombre;
    private int Cantidad;
    private double Precio;
    private Date fechaNacimiento;
    private String pais;
    private String profesion;
    private int rol_id;
    private String rolNombre;
   private String Name;

   
    
    public ModelPersona(){
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int Cantidad) {
        this.Cantidad = Cantidad;
    }


    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }

   
    
    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public int getRol_id() {
        return rol_id;
    }

    public void setRol_id(int rol_id) {
        this.rol_id = rol_id;
    }

    public String getRolNombre() {
    return rolNombre;
}

public void setRolNombre(String rolNombre) {
    this.rolNombre = rolNombre;
}

public String getNombre(String nombre){
    return nombre;
    
}

public void setName(String Name) {
    this.Name = Name;
}

public String getName(String Name){
    return Name;
    
}

    


   

  
}
