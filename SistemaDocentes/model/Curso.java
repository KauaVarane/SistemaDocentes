package model;

public class Curso {
    private String codigo;
    private String nome;
    private String area;

    public Curso(String codigo, String nome, String area) {
        this.codigo = codigo;
        this.nome   = nome;
        this.area   = area;
    }

    public String getCodigo() { return codigo; }
    public String getNome()   { return nome; }
    public String getArea()   { return area; }

    public void setNome(String nome) { this.nome = nome; }
    public void setArea(String area) { this.area = area; }

    public String[] toArray() {
        return new String[]{codigo, nome, area};
    }

    public static Curso fromArray(String[] arr) {
        return new Curso(arr[0], arr[1], arr[2]);
    }

    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}
