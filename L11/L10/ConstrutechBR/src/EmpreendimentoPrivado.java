import java.time.LocalDate;
import java.util.ArrayList;

public class EmpreendimentoPrivado extends Projeto{

     String localizacao;
     double metragemTerreno;

    public EmpreendimentoPrivado(LocalDate dataEntrada, String descricao, Profissional profissional, String localizacao, double metragemTerreno){
        super(dataEntrada, descricao, profissional);
        this.localizacao = localizacao;
        this.metragemTerreno = metragemTerreno;

    }

    public String getResumo(){
        return "Localização: " + getLocalizacao() + " | Tamanho do Terreno: " + getMetragemTerreno() + "m²";
    }
    public String getLocalizacao() {
        return localizacao;
    }
    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public void setMetragemTerreno(double metragemTerreno){
        this.metragemTerreno = metragemTerreno;
    }
    public double getMetragemTerreno() {
        return metragemTerreno;
    }
}
