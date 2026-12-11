package ec.edu.uce.pa.paquete.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedNativeQueries({
        @NamedNativeQuery(name = "Asignatura.contarRegistrados", query = "SELECT COUNT(*) FROM asignaturas")
})
@Entity
@Table(name = "asignaturas")
public class Asignatura {
    @Id
    @SequenceGenerator(name = "asig_seq", sequenceName = "asig_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "asig_seq")
    @Column(name = "asig_id")
    private Integer id;
    @Column(name = "asig_codigo")
    private String codigo;
    @Column(name = "asig_nivel")
    private String nivel;
    @Column(name = "asig_nombre")
    private String nombre;
    @Column(name = "asig_num_creditos")
    private Integer numCreditos;
    @Column(name = "asig_fecha_creacion")
    private LocalDateTime fechaCreacion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public Integer getNumCreditos() {
        return numCreditos;
    }

    public void setNumCreditos(Integer numCreditos) {
        this.numCreditos = numCreditos;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Asignatura [id=" + id + ", codigo=" + codigo + ", nivel=" + nivel + ", nombre=" + nombre
                + ", numCreditos=" + numCreditos + ", fechaCreacion=" + fechaCreacion + "]";
    }

}
