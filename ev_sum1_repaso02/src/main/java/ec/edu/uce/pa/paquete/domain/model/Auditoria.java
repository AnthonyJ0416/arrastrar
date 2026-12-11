package ec.edu.uce.pa.paquete.domain.model;

import java.time.LocalDateTime;

import jakarta.inject.Named;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="auditorias")
public class Auditoria {
    @Id
    @SequenceGenerator(name = "audi_seq", sequenceName = "audi_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audi_seq")
    @Column(name = "audi_id")
    private Integer id;
    @Column(name = "audi_nombre_metodo")
    private String nombreMetodo;
    @Column(name = "audi_argumentos")
    private String argumentos;
    @Column(name = "audi_fecha_hora_ejec")
    private LocalDateTime fechaHoraEjec;
    @Column(name = "audi_tiempo_ejecucion")
    private Long tiempoEjecucion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public String getArgumentos() {
        return argumentos;
    }

    public void setArgumentos(String argumentos) {
        this.argumentos = argumentos;
    }

    public LocalDateTime getFechaHoraEjec() {
        return fechaHoraEjec;
    }

    public void setFechaHoraEjec(LocalDateTime fechaHoraEjec) {
        this.fechaHoraEjec = fechaHoraEjec;
    }

    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }

    public void setTiempoEjecucion(Long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }

    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo + ", argumentos=" + argumentos
                + ", fechaHoraEjec=" + fechaHoraEjec + ", tiempoEjecucion=" + tiempoEjecucion + "]";
    }

}
