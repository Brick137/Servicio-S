package appServicio;

public class Profesor {

    private String nombre;
    private int grupo;
    private String asignatura;
    private String horario;

    public Profesor (String nombre, int grupo, String asignatura, String horario){
        this.nombre =  nombre;
        this.grupo =  grupo;
        this.asignatura =  asignatura;
        this.horario = horario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getGrupo() {
        return grupo;
    }

    public void setGrupo(int grupo) {
        this.grupo = grupo;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }
}
