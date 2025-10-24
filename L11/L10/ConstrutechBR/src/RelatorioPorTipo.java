import java.util.ArrayList;

public class RelatorioPorTipo implements RegistroRelatorio {
    private int tipo;

    public RelatorioPorTipo(int tipo){
        this.tipo = tipo;
    }

    @Override
    public void formatarSaida(ArrayList<Projeto> projetos){
        System.out.println("Relatorio por Tipo");
        System.out.println(gerarRelatorio(projetos));
    }

    @Override
    public String gerarRelatorio(ArrayList<Projeto> projetos){
        String relatorio = "";
        for(Projeto p : projetos){
            if (tipo == 1){ // Projetos Públicos
                if (p instanceof ProjetoPublico){
                    relatorio += "ID: " + p.getId() + " | Descrição: " + p.getDescricao() + "\n";
                }
            } else if (tipo == 2){ // Empreendimentos Privados
                if (p instanceof EmpreendimentoPrivado){
                    relatorio += "ID: " + p.getId() + " | Resumo: Localização: " + 
                                ((EmpreendimentoPrivado)p).getLocalizacao() + 
                                ", Metragem: " + ((EmpreendimentoPrivado)p).getMetragemTerreno() + "m²\n";
                }
            }
        }
        return relatorio;
    }
}
