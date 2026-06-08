package model;

public class Disciplina {
    private String codigo;
    private String nome;
    private String diaSemana;
    private String horaInicio;
    private String horasDiarias;
    private String codigoCurso;

    public Disciplina(String codigo, String nome, String diaSemana,
                      String horaInicio, String horasDiarias, String codigoCurso) {
        this.codigo = codigo;
        this.nome = nome;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horasDiarias = horasDiarias;
        this.codigoCurso = codigoCurso;
    }

    public String getCodigo()       { return codigo; }
    public String getNome()         { return nome; }
    public String getDiaSemana()    { return diaSemana; }
    public String getHoraInicio()   { return horaInicio; }
    public String getHorasDiarias() { return horasDiarias; }
    public String getCodigoCurso()  { return codigoCurso; }

    public void setNome(String nome)               { this.nome = nome; }
    public void setDiaSemana(String diaSemana)     { this.diaSemana = diaSemana; }
    public void setHoraInicio(String horaInicio)   { this.horaInicio = horaInicio; }
    public void setHorasDiarias(String hrs)        { this.horasDiarias = hrs; }
    public void setCodigoCurso(String codigoCurso) { this.codigoCurso = codigoCurso; }

    public String[] toArray() {
        return new String[]{codigo, nome, diaSemana, horaInicio, horasDiarias, codigoCurso};
    }

    public static Disciplina fromArray(String[] arr) {
        return new Disciplina(arr[0], arr[1], arr[2], arr[3], arr[4], arr[5]);
    }

    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}
