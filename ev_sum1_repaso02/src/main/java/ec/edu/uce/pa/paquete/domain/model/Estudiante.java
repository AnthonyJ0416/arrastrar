package ec.edu.uce.pa.paquete.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "estudiantes")
public class Estudiante {
    @Id
    @SequenceGenerator(name = "est_seq", sequenceName = "est_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "est_seq")
    @Column(name = "est_id")
    private Integer id;
    @Column(name = "est_cedula")
    private String cedula;
    @Column(name = "est_nombre")
    private String nombre;
    @Column(name = "est_materias_matriculadas")
    private Integer materiasMatriculadas;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Integer getMateriasMatriculadas() {
        return materiasMatriculadas;
    }
    public void setMateriasMatriculadas(Integer materiasMatriculadas) {
        this.materiasMatriculadas = materiasMatriculadas;
    }
    @Override
    public String toString() {
        return "Estudiante [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", materiasMatriculadas="
                + materiasMatriculadas + "]";
    }

    

}
