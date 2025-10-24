import java.util.ArrayList;

public class RelatorioResumido implements RegistroRelatorio{
     @Override
    public void formatarSaida(ArrayList<Projeto> projetos) {
        System.out.println("Relatorio resumido");
        System.out.println(gerarRelatorio(projetos));
    }

    @Override
    public String gerarRelatorio(ArrayList<Projeto> projetos) {
        String relatorio = "";
        for (Projeto p : projetos){
            if (p instanceof ProjetoPublico){
                relatorio += "ID: " + p.getId() + " | Info: " + p.getDescricao() + "\n";
            }
            else if (p instanceof EmpreendimentoPrivado){
                EmpreendimentoPrivado ep = (EmpreendimentoPrivado) p;
                relatorio += "ID: " + p.getId() + " | Info: Localização: " + 
                            ep.getLocalizacao() + ", Área: " + ep.getMetragemTerreno() + "m²\n";
            }
        }
        return relatorio;
    }
}
