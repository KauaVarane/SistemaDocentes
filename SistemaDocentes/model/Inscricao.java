package model;

public class Inscricao {
    private String cpfProfessor;
    private String codigoDisciplina;
    private String codigoProcesso;

    public Inscricao(String cpfProfessor, String codigoDisciplina, String codigoProcesso) {
        this.cpfProfessor      = cpfProfessor;
        this.codigoDisciplina  = codigoDisciplina;
        this.codigoProcesso    = codigoProcesso;
    }

    public String getCpfProfessor()     { return cpfProfessor; }
    public String getCodigoDisciplina() { return codigoDisciplina; }
    public String getCodigoProcesso()   { return codigoProcesso; }

    public void setCpfProfessor(String cpf)         { this.cpfProfessor = cpf; }
    public void setCodigoDisciplina(String cod)     { this.codigoDisciplina = cod; }
    public void setCodigoProcesso(String proc)      { this.codigoProcesso = proc; }

    public String[] toArray() {
        return new String[]{cpfProfessor, codigoDisciplina, codigoProcesso};
    }

    public static Inscricao fromArray(String[] arr) {
        return new Inscricao(arr[0], arr[1], arr[2]);
    }
}
