import java.util.ArrayList;
import java.util.List;

public class GeradorRelatorio {
    private List<Projeto> projetos = new ArrayList<>();

    public GeradorRelatorio(ArrayList<Projeto> projetos){
        this.projetos = projetos;
    }

    public void emitirRelatorio(RegistroRelatorio relatorio){
        relatorio.formatarSaida((ArrayList<Projeto>) projetos);
    }
}
