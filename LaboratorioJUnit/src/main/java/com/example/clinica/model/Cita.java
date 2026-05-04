package com.example.clinica.model;

public class Cita {
    private Long id;
    private String paciente;
    private String motivo;
    private EstadoCita estado;

    public Cita(Long id, String paciente, String motivo) {
        this.id = id;
        this.paciente = paciente;
        this.motivo = motivo;
        this.estado = EstadoCita.PENDIENTE;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPaciente() {
        return paciente;
    }

    public String getMotivo() {
        return motivo;
    }

    public EstadoCita getEstado() {
        return estado;
    }

    public boolean isRealizada() {
        return estado == EstadoCita.REALIZADA;
    }

    /**
     * Marca esta cita como realizada.
     */
    public void realizar() {
        this.estado = EstadoCita.REALIZADA;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((paciente == null) ? 0 : paciente.hashCode());
        result = prime * result + ((motivo == null) ? 0 : motivo.hashCode());
        result = prime * result + ((estado == null) ? 0 : estado.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Cita other = (Cita) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (paciente == null) {
            if (other.paciente != null)
                return false;
        } else if (!paciente.equals(other.paciente))
            return false;
        if (motivo == null) {
            if (other.motivo != null)
                return false;
        } else if (!motivo.equals(other.motivo))
            return false;
        if (estado != other.estado)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Cita [id=" + id + ", paciente=" + paciente + ", motivo=" + motivo + ", estado=" + estado + "]";
    }
}
