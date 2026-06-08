package model;

public class Professor {
    private String cpf;
    private String nome;
    private String area;
    private double pontuacao;

    public Professor(String cpf, String nome, String area, double pontuacao) {
        this.cpf       = cpf;
        this.nome      = nome;
        this.area      = area;
        this.pontuacao = pontuacao;
    }

    public String getCpf()        { return cpf; }
    public String getNome()       { return nome; }
    public String getArea()       { return area; }
    public double getPontuacao()  { return pontuacao; }

    public void setNome(String nome)          { this.nome = nome; }
    public void setArea(String area)          { this.area = area; }
    public void setPontuacao(double pont)     { this.pontuacao = pont; }

    public String[] toArray() {
        return new String[]{cpf, nome, area, String.valueOf(pontuacao)};
    }

    public static Professor fromArray(String[] arr) {
        double pont = 0;
        try { pont = Double.parseDouble(arr[3]); } catch (Exception e) {}
        return new Professor(arr[0], arr[1], arr[2], pont);
    }

    @Override
    public String toString() {
        return cpf + " - " + nome;
    }
}
