import java.time.LocalDate;
import java.util.ArrayList;

public abstract class Projeto {
    private int id;
    private LocalDate dataEntrada;
    private String descricao;
    private ArrayList<Profissional> profissionais = new ArrayList<>();
    private static int contador = 1;

    public Projeto(LocalDate dataEntrada, String descricao, Profissional profissional){
        setId();
        this.dataEntrada = dataEntrada;
        this.descricao = descricao;
        this.profissionais.add(profissional);
    }

    public int getId() {
        return id;
    }
    public void setId() {id = contador++;}

    public void addProfissional(Profissional profissional){
        profissionais.add(profissional);
    }
    public ArrayList<Profissional> getProfissionais() {
        return profissionais;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }
    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
